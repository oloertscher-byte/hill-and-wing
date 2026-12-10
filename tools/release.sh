#!/bin/bash
# usage: release.sh "commit message" -> the tested docs/beta/index.html goes to players: docs/index.html (HW Play, web) and www/index.html (Android bundle)
set -e
R=/home/user/repo; FONT=$(sed -n '6p' $R/www/index.html)
python3 -I - "$FONT" <<'PY'
import sys,re
s=open('/home/user/repo/docs/beta/index.html').read()
link='<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Grandstander:wght@600;800&display=swap">'
assert s.count(link)==1;a=s.replace(link,sys.argv[1])
a,n=re.subn(r"const THREE_SRC=\[[^\]]*\]","const THREE_SRC=['three.min.js']",a);assert n==1
open('/home/user/repo/www/index.html','w').write(a);open('/home/user/repo/docs/index.html','w').write(s)
PY
for f in splash.webp; do cp $R/docs/beta/$f $R/docs/$f; cp $R/docs/beta/$f $R/www/$f; done
cd $R && git add -A && git commit -qm "Freigabe: $1

Co-Authored-By: Claude Opus 5.5 <noreply@anthropic.com>
Claude-Session: https://claude.ai/code/session_017RJEYKw6FLJ11oUQzTYeHG" && git -c push.negotiate=true push 2>&1 | tail -1

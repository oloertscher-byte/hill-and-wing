#!/bin/bash
# usage: sync.sh "commit message"  -> /tmp/work/game.html becomes the TEST version (docs/beta/, loaded by HW Test). Players are not affected.
# Release to players (HW Play, web root, Android bundle www/) only with release.sh, after Oliver says "freigeben".
set -e
R=/home/user/repo
cp /tmp/work/game.html $R/docs/beta/index.html
cd $R && git add -A && git commit -qm "$1

Co-Authored-By: Claude Opus 5.5 <noreply@anthropic.com>
Claude-Session: https://claude.ai/code/session_017RJEYKw6FLJ11oUQzTYeHG" && git -c push.negotiate=true push 2>&1 | tail -1

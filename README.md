Reproducer for https://youtrack.jetbrains.com/issue/KTIJ-35661.

Duplicate the issue by:
1. Open App.kt
2. cmd-click into `StringUtils.join`
3. cmd-click into `JoinUtils.join`
4. cmd click into `isNotEmpty` which is from kotlin-stdlib

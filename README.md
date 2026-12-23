# Study-Planner

4 Swing tabs (`Subjects & Tasks`, `Today's Plan`, `Syllabus & Marks`, `Reports`) with close confirmation dialog (`X`).

```powershell
$files = (Get-ChildItem -Path "src","ui" -Recurse -Filter "*.java").FullName
javac -d bin $files
java -cp bin ui.MainFrame
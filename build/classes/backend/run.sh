#!/bin/bash
# 1. Xóa các file .class cũ để build sạch sẽ (Tùy chọn)
echo "Dang don dep file cu..."
rm -f *.class
rm -f Database/*.class

echo "Dang bien dich source code..."
javac -cp .:lib/mysql-connector-j-9.4.0.jar Database/*.java MainApp.java
# javac -cp .:lib/mysql-connector-j-9.4.0.jar Database/*.java MainApp.java
if [ $? -eq 0 ]; then
    echo "Bien dich THANH CONG! Dang chay chuong trinh..."
    echo "-------------------------------------------------"
    # 4. Chạy (Run)
    java -cp .:lib/mysql-connector-j-9.4.0.jar MainApp
else
    echo "Bien dich THAT BAI. Vui long kiem tra lai code."
fi
# java -cp .:lib/mysql-connector-j-9.4.0.jar MainApp     

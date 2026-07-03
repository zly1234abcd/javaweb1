#!/bin/bash
echo "================================"
echo "HMC 医疗系统 - 功能演示启动脚本"
echo "================================"
echo ""
echo "1️⃣  启动后端服务（端口8080）..."
cd backend
gradle bootRun -x test &
BACKEND_PID=$!
echo "✓ 后端服务已启动 (PID: $BACKEND_PID)"
echo ""
echo "2️⃣  等待服务启动..."
sleep 10
echo ""
echo "3️⃣  演示 URL："
echo "   - Swagger API 文档: http://localhost:8080/api/swagger-ui.html"
echo "   - 健康检查: http://localhost:8080/api/health"
echo ""
read -p "按 Enter 继续演示..."

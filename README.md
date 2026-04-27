\# 🚀 3-Tier Application Deployment on AWS (Manual Setup | Tomcat)



\## 📌 Project Overview

This project demonstrates the deployment of a 3-tier web application on AWS using a custom VPC, Application Load Balancer, and Auto Scaling Group, with manual infrastructure setup (no Terraform).



The application is deployed using Apache Tomcat.



\---



\## 🏗️ Architecture Overview



\### 1️⃣ Presentation Layer (Frontend)

\- Hosted on EC2 instances

\- Managed by Auto Scaling Group (ASG)

\- Traffic routed through Application Load Balancer (ALB)



\### 2️⃣ Application Layer (Backend - Tomcat)

\- Apache Tomcat deployed on EC2

\- Handles business logic

\- Communicates with database layer



\### 3️⃣ Database Layer

\- MySQL running on EC2

\- Placed in private subnet

\- Accessible only from backend servers



\---



\## 🌐 Network Architecture (Custom VPC)



\- Custom VPC (CIDR: 10.0.0.0/16)

\- Public Subnets:

&#x20; - Load Balancer

&#x20; - Bastion Host (optional)

\- Private Subnets:

&#x20; - Application Servers (Tomcat)

&#x20; - Database Server

\- Internet Gateway for public access

\- NAT Gateway for private subnet internet access



\---



\## ⚙️ Technologies Used



\- AWS EC2

\- AWS VPC

\- Application Load Balancer (ALB)

\- Auto Scaling Group (ASG)

\- Apache Tomcat

\- MySQL

\- Linux (Amazon Linux / Ubuntu)

\- Security Groups



\---



\## 🔐 Security Configuration



\- ALB: Allows HTTP (80) from internet

\- Tomcat EC2: Allows traffic only from ALB

\- DB EC2: Allows MySQL (3306) only from backend

\- SSH (22) restricted to your IP

\- Database is private (no public access)



\---



\## ⚖️ Load Balancer Configuration



\- Type: Application Load Balancer

\- Listener: HTTP (Port 80)

\- Target Group:

&#x20; - Targets: Tomcat EC2 instances

&#x20; - Health Check Path: `/`



\---



\## 🔄 Auto Scaling Configuration



\- Minimum instances: 1

\- Desired instances: 2

\- Maximum instances: 3

\- Scaling policy based on CPU utilization




package pojo;

public class employees {
    // employee_id   VARCHAR(20) PRIMARY KEY COMMENT '员工工号',
    //    full_name     VARCHAR(100) NOT NULL COMMENT '员工姓名',
    //    position      VARCHAR(50) NOT NULL COMMENT '职位',
    //    phone_number  VARCHAR(20) COMMENT '电话号码',
    //    task_count    INT DEFAULT 0 COMMENT '收集客户信息的任务数',
    //    create_time   TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    //    update_time   TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    private String employee_id;
    private String full_name;
    private String position;
    private String phone_number;
    private int task_count;
    private String create_time;
    private String update_time;

    public employees() {
    }

    public employees(String employee_id, String full_name, String position, String phone_number, int task_count, String create_time, String update_time) {
        this.employee_id = employee_id;
        this.full_name = full_name;
        this.position = position;
        this.phone_number = phone_number;
        this.task_count = task_count;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public String getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(String employee_id) {
        this.employee_id = employee_id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public int getTask_count() {
        return task_count;
    }

    public void setTask_count(int task_count) {
        this.task_count = task_count;
    }

    public String getCreate_time() {
        return create_time;
    }

    public void setCreate_time(String create_time) {
        this.create_time = create_time;
    }

    public String getUpdate_time() {
        return update_time;
    }

    public void setUpdate_time(String update_time) {
        this.update_time = update_time;
    }
    @Override
    public String toString() {
        return "employees{" +
                "employee_id='" + employee_id + '\'' +
                ", full_name='" + full_name + '\'' +
                ", position='" + position + '\'' +
                ", phone_number='" + phone_number + '\'' +
                ", task_count=" + task_count +
                ", create_time='" + create_time + '\'' +
                ", update_time='" + update_time + '\'' +
                '}';
    }
}


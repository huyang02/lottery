package dto;

import pojo.employees;

public class emp_dto {
    private String msg;
    private employees emp;
    public emp_dto(String msg, employees emp)
    {
        this.msg = msg;
        this.emp = emp;
    }

    public emp_dto() {

    }

    //get和set方法
    public String getMsg()
        {
            return msg;
        }
        public void setMsg(String msg)
        {
            this.msg = msg;
        }
        public employees getEmp()
        {
            return emp;
        }
        public void setEmp(employees emp)
        {
            this.emp = emp;
        }
        @Override
        public String toString()
            {
                return "emp_dto{" +
                        "msg='" + msg + '\'' +
                        ", emp=" + emp +
                        '}';
            }

}

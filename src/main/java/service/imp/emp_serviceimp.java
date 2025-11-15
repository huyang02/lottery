package service.imp;

import dao.emp_dao;
import dao.impl.emp_daoimpl;
import dto.emp_dto;
import pojo.employees;
import service.emp_service;

public class emp_serviceimp implements emp_service {
    private emp_dao emp_dao=new emp_daoimpl();
    @Override
    public emp_dto select_emp(String employee_id)
    {
        employees emp=emp_dao.get_emp_by_id(employee_id);
        emp_dto emp_dto=new emp_dto();
        if (emp==null) {
            emp_dto.setMsg(null);
            emp_dto.setEmp(emp);
        }else{
            emp_dto.setMsg("查询成功");
            emp_dto.setEmp(emp);
        }

       return emp_dto;
    }
}

package pojo;

import java.util.Date;

public class randomclient {

        private int id;
        private String mobilePhone;
        private String username;
        private int priceLevel;
        private String item;
        private String department;
        private String company;
        private Date createTime;

        public randomclient() {
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getMobilePhone() {
            return mobilePhone;
        }

        public void setMobilePhone(String mobilePhone) {
            this.mobilePhone = mobilePhone;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public int getPriceLevel() {
            return priceLevel;
        }

        public void setPriceLevel(int priceLevel) {
            this.priceLevel = priceLevel;
        }

        public String getItem() {
            return item;
        }

        public void setItem(String item) {
            this.item = item;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public String getCompany() {
            return company;
        }

        public void setCompany(String company) {
            this.company = company;
        }

        public Date getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Date createTime) {
            this.createTime = createTime;
        }

        @Override
        public String toString() {
            return "UserInfo{" +
                    "id=" + id +
                    ", mobilePhone='" + mobilePhone + '\'' +
                    ", username='" + username + '\'' +
                    ", priceLevel=" + priceLevel +
                    ", item='" + item + '\'' +
                    ", department='" + department + '\'' +
                    ", company='" + company + '\'' +
                    ", createTime=" + createTime +
                    '}';
        }


}

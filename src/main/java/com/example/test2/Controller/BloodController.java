package com.example.test2.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.test2.entity.Blood;

@RestController
public class BloodController {

    @GetMapping("/getForm")
    @ResponseBody
    public String getForm() {

        return "Survey Form...!! "
                + "<form action='insert' method='post'>"
                + "<table cellspacing='5' cellpadding='5'>"

                + "<tr>"
                + "<th>Id</th>"
                + "<td><input type='number' name='id'></td>"
                + "</tr>"

                + "<tr>"
                + "<th>Name</th>"
                + "<td><input type='text' name='name'></td>"
                + "</tr>"

                + "<tr>"
                + "<th>Age</th>"
                + "<td><input type='number' name='age'></td>"
                + "</tr>"

                + "<tr>"
                + "<th>Blood Group</th>"
                + "<td><input type='text' name='bloodgroup'></td>"
                + "</tr>"

                + "<tr>"
                + "<td colspan='2'>"
                + "<input type='submit' value='Submit'>"
                + "</td>"
                + "</tr>"

                + "</table>"
                + "</form>";
    }
        @PostMapping("/insert")
        @ResponseBody
        public Object insertBlood(@ModelAttribute Blood blood)
        {
            return "<table border='2' cellspacing='10' cellpadding='10'>"

                    + "<tr>"
                    + "<th>Id</th>"
                    + "<th>Name</th>"
                    + "<th>Mobile</th>"
                    + "<th>Age</th>"
                    + "<th>Blood Group</th>"
                    + "</tr>"

                    + "<tr>"
                    + "<th>" + blood.getId() + "</th>"
                    + "<th>" + blood.getName() + "</th>"
                    + "<th>" + blood.getMobile() + "</th>"
                    + "<th>" + blood.getAge() + "</th>"
                    + "<th>" + blood.getbGroup() + "</th>"
                    + "</tr>"

                    + "</table>";
        
    }
}
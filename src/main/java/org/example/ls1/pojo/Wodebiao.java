package org.example.ls1.pojo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("wodebiao")
public class Wodebiao {
    @TableId(value = "name")
    private String name;
    private String sex;
    private String age;
}

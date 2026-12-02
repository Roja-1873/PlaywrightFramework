package tests;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

//import static com.sun.xml.internal.fastinfoset.alphabet.BuiltInRestrictedAlphabets.table;

public class DataProviderDemoTests {

    @DataProvider(name = "basicData")

    public Object[][] testData() {
        return new Object[][]{{"user1@gmail.com", "passwrod1"}, {"user2@gmail.com", "password2"}};
    }

    @Test(dataProvider = "basicData")

    public void testFillForm(String email, String password){

        System.out.println(email);
        System.out.println(password);

    }

    @DataProvider(name = "HashMapData")
    public Object[][] hashMapData(){

        HashMap<String, String> user1 = new HashMap<>();
        user1.put("email", "user1@gmail.com");
        user1.put("password", "pwd1");

        HashMap<String, String> user2 = new HashMap<>();
        user2.put("email", "user2@yahoo.com");
        user2.put("password", "pwd2");

        return new Object[][] { {user1}, {user2}};

    }

    @Test(dataProvider = "HashMapData")
    public void testWithHashMap(HashMap<String, String> Data){

        System.out.println(Data.get("email"));
        System.out.println(Data.get("password"));

    }

    @DataProvider(name="jsonData")
    public Object[][] jsonData() throws IOException {
        String jsonContent = new String(Files.readAllBytes(
                Paths.get(System.getProperty("user.dir"), "src/test/resources/eventBookingData.json")));
        Type type = new TypeToken<List<HashMap<String,String>>>() {}.getType();
        List<HashMap<String,String>> list = new Gson().fromJson(jsonContent, type);
        Object[][] table = new Object[list.size()][1];

        for (int i=0; i<list.size(); i++)
        {
            table[i][0] = list.get(i);
        }
        return table;
    }

    @Test(dataProvider = "jsonData")
    public void testWithHashMap_Json(HashMap<String,String> data)
    {
        System.out.println(data.get("email"));
        System.out.println(data.get("password"));

    }



}




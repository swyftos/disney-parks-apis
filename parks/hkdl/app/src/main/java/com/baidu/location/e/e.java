package com.baidu.location.e;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e {
    public static String a = "loc.map.baidu.com";
    public static String b = "https://loc.map.baidu.com/sdk.php";
    public static String c = "https://loc.map.baidu.com/cfgs/loc/commcfgs";
    public static String d = "https://loc.map.baidu.com/cfgs/indoorloc/indoorroadnet";
    public static String e = "https://aispace.baidu.com/cfgs/indoorloc/indoorbldgrects";
    public static String f = "https://parking.baidu.com/parking/api/parkingdata/getcarportlistforlocation?";
    public static String g = "https://daup.map.baidu.com/cltr/rcvr";
    public static String h = "https://ofloc.map.baidu.com/locnu";
    public static String i = "https://ofloc.map.baidu.com/LocBrokerService/do_loc_map_match";
    public static String j = "https://ofloc.map.baidu.com/PlanarStartService/detect_parking_exits";
    public static String k = "https://loc.map.baidu.com/cc.php";

    public static void a() {
        for (Field field : e.class.getDeclaredFields()) {
            if (field.getType().equals(String.class) && Modifier.isStatic(field.getModifiers())) {
                try {
                    field.set(null, field.get(null).toString().replace("//" + a, "//cnloc.map.baidu.com"));
                } catch (Exception unused) {
                }
            }
        }
    }
}

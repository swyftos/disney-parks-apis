package com.venuenext.vncoredata.data;

import android.app.Application;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.data.storage.VNCryptoHelper;
import com.venuenext.vncoredata.data.storage.file.Settings;
import io.jsonwebtoken.JwsHeader;
import java.io.InputStream;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Organization {
    private String m_Alg;
    private Environments m_List;
    private String m_Name;
    private String m_Product;

    public static class Environment {
        private String m_Key;
        private String m_Name;
        private String m_Url;

        private Environment(String str, String str2, String str3) {
            this.m_Key = str3;
            this.m_Url = str2;
            this.m_Name = str;
        }

        public static Environment create(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("key");
            String strOptString2 = jSONObject.optString("environment_url");
            String strOptString3 = jSONObject.optString("name");
            if (strOptString == null || strOptString.length() <= 0 || strOptString2 == null || strOptString2.length() <= 0 || strOptString3 == null || strOptString3.length() <= 0) {
                return null;
            }
            return new Environment(strOptString3, strOptString2, strOptString);
        }

        public String getKey() {
            return this.m_Key;
        }

        public String getName() {
            return this.m_Name;
        }

        public String getUrl() {
            return this.m_Url;
        }
    }

    public static class Environments extends ArrayList<Environment> {
        public static Environments create(JSONArray jSONArray) {
            Environments environments = new Environments();
            for (int i = 0; i < jSONArray.length(); i++) {
                Environment environmentCreate = Environment.create(jSONArray.optJSONObject(i));
                if (environmentCreate != null) {
                    environments.add(environmentCreate);
                }
            }
            if (environments.size() > 0) {
                return environments;
            }
            return null;
        }

        Environment getEnvironment(String str) {
            if (size() == 1) {
                return get(0);
            }
            for (Environment environment : this) {
                if (environment.getName().equals(str)) {
                    return environment;
                }
            }
            return null;
        }
    }

    @Instrumented
    public static class Organizations extends ArrayList<Organization> {
        private static Organizations g_Instance;
        private Environment m_Environment;
        private Organization m_Organization;

        private Organizations() {
        }

        public static Organizations create(Application application, String str) {
            int identifier = application.getResources().getIdentifier("target", "raw", application.getPackageName());
            if (identifier != 0) {
                Organizations organizationsDecrypt = decrypt(application.getResources().openRawResource(identifier), str);
                if (organizationsDecrypt.size() <= 0) {
                    organizationsDecrypt = null;
                }
                g_Instance = organizationsDecrypt;
            }
            return g_Instance;
        }

        public static Organizations decrypt(InputStream inputStream, String str) {
            System.out.println("Decrypt with " + str + " mode.");
            if (str.equals("aes-256-gcm")) {
                return decryptAES256GCM(inputStream);
            }
            throw new RuntimeException("Failed to decrypt VN provided configuration file. Crypto algorithm $decryptionMode is not supported.");
        }

        private static Organizations decryptAES256GCM(InputStream inputStream) {
            Organizations organizations = new Organizations();
            try {
                JSONArray jSONArray = new JSONArray(VNCryptoHelper.INSTANCE.decryptAESGCM256(inputStream, null));
                for (int i = 0; i < jSONArray.length(); i++) {
                    Organization organizationCreate = Organization.create(jSONArray.optJSONObject(i));
                    if (organizationCreate != null) {
                        organizations.add(organizationCreate);
                    }
                }
                return organizations;
            } catch (Exception e) {
                LogInstrumentation.e("VNCrypto", "Failed to decrypt VN provided configuration file with GCM encryption.", e);
                return organizations;
            }
        }

        public static Organizations getInstance() {
            return g_Instance;
        }

        public Environment getEnvironment() {
            if (this.m_Environment == null) {
                if (size() != 1) {
                    String cachedAppName = Settings.getInstance().getCachedAppName();
                    for (Organization organization : this) {
                        if (organization.getName().equals(cachedAppName)) {
                            this.m_Organization = organization;
                            break;
                        }
                    }
                } else {
                    this.m_Organization = get(0);
                }
                Organization organization2 = this.m_Organization;
                if (organization2 != null) {
                    this.m_Environment = organization2.getEnvironment(Settings.getInstance().getEnvironment());
                }
            }
            return this.m_Environment;
        }

        public Organization getOrganization() {
            return this.m_Organization;
        }

        public void setEnvironment(String str, String str2) {
            Settings.getInstance().setCachedAppName(str);
            Settings.getInstance().setEnvironment(str2);
            this.m_Environment = null;
        }
    }

    private Organization(String str, String str2, Environments environments, String str3) {
        this.m_Name = str;
        this.m_Product = str2;
        this.m_List = environments;
        this.m_Alg = str3;
    }

    static Organization create(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("name");
        String strOptString2 = jSONObject.optString("product");
        String strOptString3 = jSONObject.optString(JwsHeader.ALGORITHM);
        Environments environmentsCreate = Environments.create(jSONObject.optJSONArray("list"));
        if (environmentsCreate == null || strOptString == null) {
            return null;
        }
        return new Organization(strOptString, strOptString2, environmentsCreate, strOptString3);
    }

    public String getAlg() {
        return this.m_Alg;
    }

    public Environment getEnvironment(String str) {
        return this.m_List.getEnvironment(str);
    }

    public Environments getEnvironments() {
        return this.m_List;
    }

    public String getName() {
        return this.m_Name;
    }

    public String getProduct() {
        return this.m_Product;
    }
}

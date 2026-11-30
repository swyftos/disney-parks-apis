package com.baidu.android.bbalbs.common.util;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.system.ErrnoException;
import android.system.Os;
import android.text.TextUtils;
import apptentive.com.android.feedback.model.payloads.Payload;
import com.baidu.android.bbalbs.common.security.AESUtil;
import com.baidu.android.bbalbs.common.security.Base64;
import com.baidu.android.bbalbs.common.security.MD5Util;
import com.baidu.android.bbalbs.common.security.SHA1Util;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public final class DeviceId {
    private static final String ACTION_GLAXY_CUID = "com.baidu.intent.action.GALAXY";
    private static final String AES_KEY = new String(Base64.decode(new byte[]{77, 122, 65, 121, 77, 84, 73, 120, 77, 68, 73, 61})) + new String(Base64.decode(new byte[]{90, 71, 108, 106, 100, 87, 82, 112, 89, 87, 73, 61}));
    private static final boolean CONFIG_WRITE_V1_STORAGE = false;
    private static final boolean DEBUG = false;
    private static final String DEFAULT_TM_DEVICEID = "";
    private static final String EXT_DIR = "backups/.SystemConfig";
    private static final String EXT_FILE = ".cuid";
    private static final String EXT_FILE_V2 = ".cuid2";
    private static final String KEY_DEVICE_ID = "com.baidu.deviceid";
    private static final String KEY_DEVICE_ID_V2 = "com.baidu.deviceid.v2";
    private static final String KEY_FLAG = "bd_setting_i";
    private static final String META_KEY_GALAXY_SF = "galaxy_sf";
    private static final String META_KEY_GLAXY_DATA = "galaxy_data";
    private static final String OLD_EXT_DIR = "baidu";
    private static final String RSA_ALGORITHM = "RSA/ECB/PKCS1Padding";
    private static final int SDK_ANDROID_M = 23;
    private static final String SELF_CUID_FILE = "libcuid.so";
    private static final int STORAGE_SDCARD_V1 = 4;
    private static final int STORAGE_SDCARD_V2 = 8;
    private static final int STORAGE_SELF_FILE = 16;
    private static final int STORAGE_SYSTEM_SETTING_V1 = 1;
    private static final int STORAGE_SYSTEM_SETTING_V2 = 2;
    private static final int S_IRGRP = 32;
    private static final int S_IROTH = 4;
    private static final int S_IRUSR = 256;
    private static final int S_IRWXG = 56;
    private static final int S_IRWXO = 7;
    private static final int S_IRWXU = 448;
    private static final int S_IWGRP = 16;
    private static final int S_IWOTH = 2;
    private static final int S_IWUSR = 128;
    private static final int S_IXGRP = 8;
    private static final int S_IXOTH = 1;
    private static final int S_IXUSR = 64;
    private static final String TAG = "DeviceId";
    private static d sCachedCuidInfo = null;
    private static final String sDEncoded = "ZGV2aWNlaWQ=";
    private static boolean sDataCuidInfoShable = true;
    private static final String sIEncoded = "aW1laQ==";
    private static final String sVEncoded = "dmVy";
    private final Context mContext;
    private PublicKey mPublicKey;
    private int mSaveMask = 0;

    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            int i = cVar2.b - cVar.b;
            if (i != 0) {
                return i;
            }
            boolean z = cVar.d;
            if (z && cVar2.d) {
                return 0;
            }
            if (z) {
                return -1;
            }
            if (cVar2.d) {
                return 1;
            }
            return i;
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;

        b(d dVar) {
            this.a = dVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0056  */
        /* JADX WARN: Code duplicated, block: B:23:0x0094  */
        /* JADX WARN: Code duplicated, block: B:34:0x00cd A[PHI: r0
  0x00cd: PHI (r0v15 java.lang.String) = (r0v2 java.lang.String), (r0v2 java.lang.String), (r0v19 java.lang.String) binds: [B:27:0x00b2, B:35:0x00d1, B:33:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            DeviceId deviceId;
            String str;
            d dVar = new d(null);
            d dVar2 = this.a;
            dVar.b = dVar2.b;
            dVar.a = dVar2.a;
            File file = new File(DeviceId.this.mContext.getFilesDir(), DeviceId.SELF_CUID_FILE);
            String strEncryptCUIDInfo = DeviceId.encryptCUIDInfo(dVar.d());
            if (file.exists()) {
                d dVarA = d.a(DeviceId.decryptCUIDInfo(DeviceId.getFileContent(file)));
                if (dVarA != null) {
                    if (DeviceId.this.fixCUIDInfoByIE(dVarA)) {
                        DeviceId.this.writeToCuidFile(DeviceId.encryptCUIDInfo(dVarA.d()));
                    }
                } else if (dVarA == null) {
                    DeviceId.this.writeToCuidFile(strEncryptCUIDInfo);
                }
            } else {
                DeviceId.this.writeToCuidFile(strEncryptCUIDInfo);
            }
            boolean zHasWriteSettingsPermission = DeviceId.this.hasWriteSettingsPermission();
            if (zHasWriteSettingsPermission) {
                String systemSettingValue = DeviceId.this.getSystemSettingValue(DeviceId.KEY_DEVICE_ID_V2);
                if (TextUtils.isEmpty(systemSettingValue)) {
                    DeviceId.this.tryPutSystemSettingValue(DeviceId.KEY_DEVICE_ID_V2, strEncryptCUIDInfo);
                } else {
                    d dVarA2 = d.a(DeviceId.decryptCUIDInfo(systemSettingValue));
                    if (dVarA2 != null) {
                        if (DeviceId.this.fixCUIDInfoByIE(dVarA2)) {
                            DeviceId.this.tryPutSystemSettingValue(DeviceId.KEY_DEVICE_ID_V2, DeviceId.encryptCUIDInfo(dVarA2.d()));
                        }
                    } else if (dVarA2 == null) {
                        DeviceId.this.tryPutSystemSettingValue(DeviceId.KEY_DEVICE_ID_V2, strEncryptCUIDInfo);
                    }
                }
            }
            boolean zCheckSelfPermission = DeviceId.this.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
            if (zCheckSelfPermission) {
                if (new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid2").exists()) {
                    d cuidInfoFromExternalV2 = DeviceId.this.getCuidInfoFromExternalV2();
                    if (cuidInfoFromExternalV2 != null) {
                        if (DeviceId.this.fixCUIDInfoByIE(cuidInfoFromExternalV2)) {
                            strEncryptCUIDInfo = DeviceId.encryptCUIDInfo(cuidInfoFromExternalV2.d());
                            DeviceId.setExternalV2DeviceId(strEncryptCUIDInfo);
                        }
                    } else if (cuidInfoFromExternalV2 == null) {
                        DeviceId.setExternalV2DeviceId(strEncryptCUIDInfo);
                    }
                } else {
                    DeviceId.setExternalV2DeviceId(strEncryptCUIDInfo);
                }
            }
            if (zHasWriteSettingsPermission) {
                String systemSettingValue2 = DeviceId.this.getSystemSettingValue(DeviceId.KEY_FLAG);
                if (d.a(TextUtils.isEmpty(systemSettingValue2) ? 0 : systemSettingValue2.length())) {
                    deviceId = DeviceId.this;
                    str = "O";
                } else if (d.b(systemSettingValue2)) {
                    deviceId = DeviceId.this;
                    str = "0";
                }
                deviceId.tryPutSystemSettingValue(DeviceId.KEY_FLAG, str);
            }
            if (zCheckSelfPermission && new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid").exists()) {
                d externalV1DeviceId = DeviceId.this.getExternalV1DeviceId(DeviceId.this.getDefaultFlag(DeviceId.DEFAULT_TM_DEVICEID));
                if (externalV1DeviceId == null || !DeviceId.this.fixCUIDInfoByIE(externalV1DeviceId)) {
                    return;
                }
                DeviceId.setExternalDeviceId(externalV1DeviceId.b, externalV1DeviceId.a);
            }
        }
    }

    private static class c {
        public ApplicationInfo a;
        public int b;
        public boolean c;
        public boolean d;

        private c() {
            this.b = 0;
            this.c = false;
            this.d = false;
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    @Instrumented
    private static class d {
        public String a;
        public String b;
        public int c;
        public int d;

        private d() {
            this.c = 2;
            this.d = 0;
        }

        public static d a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                String str2 = "0";
                String strOptString = "0";
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!DeviceId.getBase64DecodeStr(DeviceId.sDEncoded).equals(next) && !DeviceId.getBase64DecodeStr(DeviceId.sVEncoded).equals(next)) {
                        strOptString = jSONObject.optString(next, "0");
                    }
                }
                String string = jSONObject.getString(DeviceId.getBase64DecodeStr(DeviceId.sDEncoded));
                int i = jSONObject.getInt(DeviceId.getBase64DecodeStr(DeviceId.sVEncoded));
                int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
                if (!TextUtils.isEmpty(string)) {
                    d dVar = new d();
                    dVar.a = string;
                    dVar.c = i;
                    dVar.d = length;
                    if (length < 14) {
                        if (!TextUtils.isEmpty(strOptString)) {
                            str2 = strOptString;
                        }
                        dVar.b = str2;
                    }
                    return dVar;
                }
            } catch (JSONException e) {
                DeviceId.handleThrowable(e);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static d b(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            d dVar = new d();
            dVar.a = str;
            int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
            dVar.d = length;
            if (length < 14) {
                if (TextUtils.isEmpty(str2)) {
                    str2 = "0";
                }
                dVar.b = str2;
            }
            return dVar;
        }

        public boolean c() {
            return b(this.b);
        }

        public String d() {
            try {
                JSONObject jSONObjectPut = new JSONObject().put(DeviceId.getBase64DecodeStr(DeviceId.sDEncoded), this.a).put(DeviceId.getBase64DecodeStr(DeviceId.sIEncoded), this.b).put(DeviceId.getBase64DecodeStr(DeviceId.sVEncoded), this.c);
                return jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
            } catch (JSONException e) {
                DeviceId.handleThrowable(e);
                return null;
            }
        }

        /* synthetic */ d(a aVar) {
            this();
        }

        public boolean b() {
            return a(this.d);
        }

        public static boolean b(String str) {
            return TextUtils.isEmpty(str);
        }

        public String a() {
            String str = this.b;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.a + "|" + str;
        }

        public static boolean a(int i) {
            return i >= 14;
        }
    }

    static class e {
        static boolean a(String str, int i) {
            try {
                Os.chmod(str, i);
                return true;
            } catch (ErrnoException | Exception e) {
                DeviceId.handleThrowable(e);
                return false;
            }
        }
    }

    private DeviceId(Context context) throws Throwable {
        this.mContext = context.getApplicationContext();
        initPublicKey();
    }

    private static String byte2hex(byte[] bArr) {
        StringBuilder sb2;
        if (bArr == null) {
            throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
        }
        String string = DEFAULT_TM_DEVICEID;
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                sb2 = new StringBuilder();
                sb2.append(string);
                string = "0";
            } else {
                sb2 = new StringBuilder();
            }
            sb2.append(string);
            sb2.append(hexString);
            string = sb2.toString();
        }
        return string.toLowerCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkSelfPermission(String str) {
        return this.mContext.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    private List<c> collectBuddyInfos(Intent intent, boolean z) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.mContext.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.applicationInfo != null) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), S_IWUSR).metaData;
                        if (bundle != null) {
                            String string = bundle.getString(META_KEY_GLAXY_DATA);
                            if (!TextUtils.isEmpty(string)) {
                                byte[] bArrDecode = Base64.decode(string.getBytes("utf-8"));
                                JSONObject jSONObject = new JSONObject(new String(bArrDecode));
                                c cVar = new c(null);
                                cVar.b = jSONObject.getInt("priority");
                                cVar.a = resolveInfo.activityInfo.applicationInfo;
                                if (this.mContext.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    cVar.d = true;
                                }
                                if (z) {
                                    String string2 = bundle.getString(META_KEY_GALAXY_SF);
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, S_IXUSR);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i = 0; i < length; i++) {
                                            strArr[i] = jSONArray.getString(i);
                                        }
                                        if (isSigsEqual(strArr, formatAndroidSigArray(packageInfo.signatures))) {
                                            byte[] bArrDecryptByPublicKey = decryptByPublicKey(Base64.decode(string2.getBytes()), this.mPublicKey);
                                            byte[] bArrSha1 = SHA1Util.sha1(bArrDecode);
                                            if (bArrDecryptByPublicKey != null && Arrays.equals(bArrDecryptByPublicKey, bArrSha1)) {
                                                cVar.c = true;
                                            }
                                        }
                                    }
                                }
                                arrayList.add(cVar);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    private static byte[] decryptByPublicKey(byte[] bArr, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance(RSA_ALGORITHM);
        cipher.init(2, publicKey);
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String decryptCUIDInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str2 = AES_KEY;
            return new String(AESUtil.decrypt(str2, str2, Base64.decode(str.getBytes())));
        } catch (Exception e2) {
            handleThrowable(e2);
            return DEFAULT_TM_DEVICEID;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String encryptCUIDInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str2 = AES_KEY;
            return Base64.encode(AESUtil.encrypt(str2, str2, str.getBytes()), "utf-8");
        } catch (UnsupportedEncodingException | Exception e2) {
            handleThrowable(e2);
            return DEFAULT_TM_DEVICEID;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fixCUIDInfoByIE(d dVar) {
        String str;
        if (dVar.b()) {
            str = "O";
        } else {
            if (!dVar.c()) {
                return false;
            }
            str = "0";
        }
        dVar.b = str;
        return true;
    }

    private String[] formatAndroidSigArray(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = byte2hex(SHA1Util.sha1(signatureArr[i].toByteArray()));
        }
        return strArr;
    }

    private static String getAndroidId(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        return TextUtils.isEmpty(string) ? DEFAULT_TM_DEVICEID : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getBase64DecodeStr(String str) {
        return new String(Base64.decode(str.getBytes()));
    }

    public static String getCUID(Context context) {
        return getOrCreateCUIDInfo(context).a();
    }

    private d getCUIDInfo() throws Throwable {
        boolean z;
        String defaultFlag;
        List<c> listCollectBuddyInfos = collectBuddyInfos(new Intent(ACTION_GLAXY_CUID).setPackage(this.mContext.getPackageName()), true);
        boolean z2 = false;
        if (listCollectBuddyInfos == null || listCollectBuddyInfos.size() == 0) {
            for (int i = 0; i < 3; i++) {
                LogInstrumentation.w(TAG, "galaxy lib host missing meta-data,make sure you know the right way to integrate galaxy");
            }
            z = false;
        } else {
            z = listCollectBuddyInfos.get(0).c;
            if (!z) {
                for (int i2 = 0; i2 < 3; i2++) {
                    LogInstrumentation.w(TAG, "galaxy config err, In the release version of the signature should be matched");
                }
            }
        }
        File file = new File(this.mContext.getFilesDir(), SELF_CUID_FILE);
        a aVar = null;
        d dVarA = file.exists() ? d.a(decryptCUIDInfo(getFileContent(file))) : null;
        if (dVarA == null) {
            this.mSaveMask |= 16;
            List<c> listCollectBuddyInfos2 = collectBuddyInfos(new Intent(ACTION_GLAXY_CUID), z);
            if (listCollectBuddyInfos2 != null) {
                File filesDir = this.mContext.getFilesDir();
                String name = "files";
                if (!"files".equals(filesDir.getName())) {
                    LogInstrumentation.e(TAG, "fetal error:: app files dir name is unexpectedly :: " + filesDir.getAbsolutePath());
                    name = filesDir.getName();
                }
                for (c cVar : listCollectBuddyInfos2) {
                    if (!cVar.d) {
                        File file2 = new File(new File(cVar.a.dataDir, name), SELF_CUID_FILE);
                        if (file2.exists() && (dVarA = d.a(decryptCUIDInfo(getFileContent(file2)))) != null) {
                            break;
                        }
                    }
                }
            }
        }
        if (dVarA == null) {
            dVarA = d.a(decryptCUIDInfo(getSystemSettingValue(KEY_DEVICE_ID_V2)));
        }
        boolean zCheckSelfPermission = checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE");
        if (dVarA == null && zCheckSelfPermission) {
            this.mSaveMask |= 2;
            dVarA = getCuidInfoFromExternalV2();
        }
        if (dVarA == null) {
            this.mSaveMask |= 8;
            dVarA = getCUidInfoFromSystemSettingV1();
        }
        if (dVarA == null && zCheckSelfPermission) {
            this.mSaveMask |= 1;
            defaultFlag = getDefaultFlag(DEFAULT_TM_DEVICEID);
            dVarA = getExternalV1DeviceId(defaultFlag);
            z2 = true;
        } else {
            defaultFlag = null;
        }
        if (dVarA == null) {
            this.mSaveMask |= 4;
            if (!z2) {
                defaultFlag = getDefaultFlag(DEFAULT_TM_DEVICEID);
            }
            dVarA = new d(aVar);
            dVarA.a = MD5Util.toMd5(("com.baidu" + getAndroidId(this.mContext)).getBytes(), true);
            dVarA.b = defaultFlag;
        }
        fixCUIDInfoByIE(dVarA);
        writeJobThread(dVarA);
        return dVarA;
    }

    private d getCUidInfoFromSystemSettingV1() {
        return d.b(getSystemSettingValue(KEY_DEVICE_ID), getSystemSettingValue(KEY_FLAG));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d getCuidInfoFromExternalV2() throws Throwable {
        File file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid2");
        if (!file.exists()) {
            return null;
        }
        String fileContent = getFileContent(file);
        if (TextUtils.isEmpty(fileContent)) {
            return null;
        }
        try {
            String str = AES_KEY;
            return d.a(new String(AESUtil.decrypt(str, str, Base64.decode(fileContent.getBytes()))));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDefaultFlag(String str) {
        return "0";
    }

    public static String getDeviceID(Context context) {
        return getOrCreateCUIDInfo(context).a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d getExternalV1DeviceId(String str) {
        String str2;
        String str3 = DEFAULT_TM_DEVICEID;
        File file = new File(Environment.getExternalStorageDirectory(), "baidu/.cuid");
        if (!file.exists()) {
            file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid");
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append(Payload.LINE_END);
            }
            bufferedReader.close();
            String str4 = AES_KEY;
            String[] strArrSplit = new String(AESUtil.decrypt(str4, str4, Base64.decode(sb2.toString().getBytes()))).split("=");
            if (strArrSplit == null || strArrSplit.length != 2) {
                str2 = DEFAULT_TM_DEVICEID;
            } else {
                str2 = strArrSplit[0];
                try {
                    str3 = strArrSplit[1];
                } catch (FileNotFoundException | IOException | Exception unused) {
                }
            }
        } catch (FileNotFoundException | IOException | Exception unused2) {
        }
        return d.b(str3, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFileContent(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                try {
                    char[] cArr = new char[8192];
                    CharArrayWriter charArrayWriter = new CharArrayWriter();
                    while (true) {
                        int i = fileReader.read(cArr);
                        if (i <= 0) {
                            String string = charArrayWriter.toString();
                            try {
                                fileReader.close();
                                return string;
                            } catch (Exception e2) {
                                handleThrowable(e2);
                                return string;
                            }
                        }
                        charArrayWriter.write(cArr, 0, i);
                        th = th;
                        fileReader2 = fileReader;
                        if (fileReader2 != null) {
                            try {
                                fileReader2.close();
                            } catch (Exception e3) {
                                handleThrowable(e3);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    handleThrowable(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e5) {
                            handleThrowable(e5);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileReader2 = fileReader;
            }
        } catch (Exception e6) {
            e = e6;
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static d getOrCreateCUIDInfo(Context context) {
        if (sCachedCuidInfo == null) {
            synchronized (d.class) {
                try {
                    if (sCachedCuidInfo == null) {
                        SystemClock.uptimeMillis();
                        sCachedCuidInfo = new DeviceId(context).getCUIDInfo();
                        SystemClock.uptimeMillis();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sCachedCuidInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSystemSettingValue(String str) {
        try {
            return Settings.System.getString(this.mContext.getContentResolver(), str);
        } catch (Exception e2) {
            handleThrowable(e2);
            return null;
        }
    }

    private Runnable getWriteRunnable(d dVar) {
        return new b(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleThrowable(Throwable th) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasWriteSettingsPermission() {
        return checkSelfPermission("android.permission.WRITE_SETTINGS");
    }

    private void initPublicKey() throws Throwable {
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            try {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(com.baidu.android.bbalbs.common.util.a.a());
                try {
                    this.mPublicKey = CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream2).getPublicKey();
                    byteArrayInputStream2.close();
                } catch (Exception unused) {
                    byteArrayInputStream = byteArrayInputStream2;
                    if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    byteArrayInputStream = byteArrayInputStream2;
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception e2) {
                            handleThrowable(e2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                handleThrowable(e3);
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean isSigsEqual(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    public static void setCuidDataShable(Context context, boolean z) {
        File file = new File(context.getApplicationContext().getFilesDir(), SELF_CUID_FILE);
        Context applicationContext = context.getApplicationContext();
        if (file.exists() && (sCachedCuidInfo == null || sDataCuidInfoShable != z)) {
            tryToModifyChmodForSelfFile(applicationContext, z);
        }
        sDataCuidInfoShable = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setExternalDeviceId(String str, String str2) {
        File file;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file2 = new File(Environment.getExternalStorageDirectory(), EXT_DIR);
        File file3 = new File(file2, EXT_FILE);
        try {
            if (file2.exists() && !file2.isDirectory()) {
                Random random = new Random();
                File parentFile = file2.getParentFile();
                String name = file2.getName();
                do {
                    file = new File(parentFile, name + random.nextInt() + ".tmp");
                } while (file.exists());
                file2.renameTo(file);
                file.delete();
            }
            file2.mkdirs();
            FileWriter fileWriter = new FileWriter(file3, false);
            String str3 = AES_KEY;
            fileWriter.write(Base64.encode(AESUtil.encrypt(str3, str3, (str + "=" + str2).getBytes()), "utf-8"));
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException | Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setExternalV2DeviceId(String str) {
        File file;
        File file2 = new File(Environment.getExternalStorageDirectory(), EXT_DIR);
        File file3 = new File(file2, EXT_FILE_V2);
        try {
            if (file2.exists() && !file2.isDirectory()) {
                Random random = new Random();
                File parentFile = file2.getParentFile();
                String name = file2.getName();
                do {
                    file = new File(parentFile, name + random.nextInt() + ".tmp");
                } while (file.exists());
                file2.renameTo(file);
                file.delete();
            }
            file2.mkdirs();
            FileWriter fileWriter = new FileWriter(file3, false);
            fileWriter.write(str);
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException | Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean tryPutSystemSettingValue(String str, String str2) {
        try {
            return Settings.System.putString(this.mContext.getContentResolver(), str, str2);
        } catch (Exception e2) {
            handleThrowable(e2);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    private static boolean tryToModifyChmodForSelfFile(Context context, boolean z) {
        File file = new File(context.getApplicationContext().getFilesDir(), SELF_CUID_FILE);
        if (file.exists()) {
            return e.a(file.getAbsolutePath(), z ? 436 : 432);
        }
        return false;
    }

    private synchronized void writeJobThread(d dVar) {
        new Thread(getWriteRunnable(dVar)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public boolean writeToCuidFile(String str) {
        String absolutePath;
        int i;
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                fileOutputStreamOpenFileOutput = this.mContext.openFileOutput(SELF_CUID_FILE, 0);
                fileOutputStreamOpenFileOutput.write(str.getBytes());
                fileOutputStreamOpenFileOutput.flush();
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception e2) {
                    handleThrowable(e2);
                }
                if (sDataCuidInfoShable) {
                    absolutePath = new File(this.mContext.getFilesDir(), SELF_CUID_FILE).getAbsolutePath();
                    i = 436;
                } else {
                    if (sDataCuidInfoShable) {
                        return true;
                    }
                    absolutePath = new File(this.mContext.getFilesDir(), SELF_CUID_FILE).getAbsolutePath();
                    i = 432;
                }
                return e.a(absolutePath, i);
            } catch (Exception e3) {
                handleThrowable(e3);
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception e4) {
                        handleThrowable(e4);
                    }
                }
                return false;
            }
        } catch (Throwable th) {
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception e5) {
                    handleThrowable(e5);
                }
            }
            throw th;
        }
    }

    private static void writeToFile(File file, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream2.write(bArr);
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        handleThrowable(e);
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (SecurityException e3) {
                        e = e3;
                        fileOutputStream = fileOutputStream2;
                        handleThrowable(e);
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e4) {
                                handleThrowable(e4);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    handleThrowable(e5);
                }
            } catch (IOException e6) {
                e = e6;
            } catch (SecurityException e7) {
                e = e7;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

package com.yasirkula.unity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.webkit.MimeTypeMap;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.apache.tika.mime.MimeTypes;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class NativeShare {
    public static boolean alwaysUseCustomShareDialog = false;
    public static String authority;
    private static int isXiaomiOrMIUI;
    public static NativeShareResultReceiver shareResultReceiver;

    private static ArrayList<String> ConvertArrayToArrayList(String[] strArr) {
        ArrayList<String> arrayList = new ArrayList<>(strArr.length);
        for (String str : strArr) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public static Intent CreateIntentFromBundle(Context context, Bundle bundle, ArrayList<Uri> arrayList) {
        String str;
        int i;
        String mimeTypeFromExtension;
        int iIndexOf;
        String string = bundle.getString(NativeShareFragment.SUBJECT_ID);
        String string2 = bundle.getString(NativeShareFragment.TEXT_ID);
        String string3 = bundle.getString(NativeShareFragment.TITLE_ID);
        ArrayList<String> stringArrayList = bundle.getStringArrayList(NativeShareFragment.FILES_ID);
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList(NativeShareFragment.MIMES_ID);
        ArrayList<String> stringArrayList3 = bundle.getStringArrayList(NativeShareFragment.EMAIL_RECIPIENTS_ID);
        ArrayList<String> stringArrayList4 = bundle.getStringArrayList(NativeShareFragment.TARGET_PACKAGE_ID);
        ArrayList<String> stringArrayList5 = bundle.getStringArrayList(NativeShareFragment.TARGET_CLASS_ID);
        Intent intent = new Intent();
        if (string.length() > 0) {
            intent.putExtra("android.intent.extra.SUBJECT", string);
        }
        if (string2.length() > 0) {
            intent.putExtra("android.intent.extra.TEXT", string2);
        }
        if (stringArrayList.size() > 0) {
            String str2 = null;
            String str3 = null;
            int i2 = 0;
            while (true) {
                if (i2 >= stringArrayList.size()) {
                    i = 1;
                    break;
                }
                if (stringArrayList2.get(i2).length() <= 0) {
                    i = 1;
                    int iLastIndexOf = stringArrayList.get(i2).lastIndexOf(46);
                    if (iLastIndexOf >= 0 && iLastIndexOf != stringArrayList.get(i2).length() - 1) {
                        mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(stringArrayList.get(i2).substring(iLastIndexOf + 1).toLowerCase(Locale.ENGLISH));
                    }
                    str2 = "*";
                    str3 = str2;
                    break;
                }
                mimeTypeFromExtension = stringArrayList2.get(i2);
                i = 1;
                if (mimeTypeFromExtension != null && mimeTypeFromExtension.length() != 0 && (iIndexOf = mimeTypeFromExtension.indexOf(47)) > 0 && iIndexOf != mimeTypeFromExtension.length() - 1) {
                    ArrayList<String> arrayList2 = stringArrayList2;
                    String strSubstring = mimeTypeFromExtension.substring(0, iIndexOf);
                    String strSubstring2 = mimeTypeFromExtension.substring(iIndexOf + 1);
                    if (str2 == null) {
                        str2 = strSubstring;
                    } else if (!str2.equals(strSubstring)) {
                    }
                    if (str3 == null) {
                        str3 = strSubstring2;
                    } else if (!str3.equals(strSubstring2)) {
                        str3 = "*";
                    }
                    i2++;
                    stringArrayList2 = arrayList2;
                }
                str2 = "*";
                str3 = str2;
                break;
            }
            str = str2 + Constants.SEPARATOR + str3;
            if (stringArrayList.size() == i) {
                intent.setAction("android.intent.action.SEND");
                Uri uriForFile = NativeShareContentProvider.getUriForFile(context, authority, new File(stringArrayList.get(0)));
                arrayList.add(uriForFile);
                intent.putExtra("android.intent.extra.STREAM", uriForFile);
            } else {
                intent.setAction("android.intent.action.SEND_MULTIPLE");
                for (int i3 = 0; i3 < stringArrayList.size(); i3++) {
                    arrayList.add(NativeShareContentProvider.getUriForFile(context, authority, new File(stringArrayList.get(i3))));
                }
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
            }
        } else {
            intent.setAction("android.intent.action.SEND");
            str = MimeTypes.PLAIN_TEXT;
        }
        if (stringArrayList3.size() > 0) {
            String[] strArr = new String[stringArrayList3.size()];
            stringArrayList3.toArray(strArr);
            intent.putExtra("android.intent.extra.EMAIL", strArr);
        }
        if (string3.length() > 0) {
            intent.putExtra("android.intent.extra.TITLE", string3);
        }
        intent.setType(str);
        intent.setFlags(1);
        if (stringArrayList4.size() == 1) {
            intent.setPackage(stringArrayList4.get(0));
            if (stringArrayList5.get(0).length() > 0) {
                intent.setClassName(stringArrayList4.get(0), stringArrayList5.get(0));
            }
        }
        return intent;
    }

    public static String FindMatchingTarget(Context context, String str, String str2) {
        ActivityInfo[] activityInfoArr;
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(1);
        if (installedPackages == null) {
            return "";
        }
        Pattern patternCompile = Pattern.compile(str);
        Pattern patternCompile2 = str2.length() > 0 ? Pattern.compile(str2) : null;
        for (PackageInfo packageInfo : installedPackages) {
            if (patternCompile.matcher(packageInfo.packageName).find() && (activityInfoArr = packageInfo.activities) != null) {
                for (ActivityInfo activityInfo : activityInfoArr) {
                    if (patternCompile2 == null || patternCompile2.matcher(activityInfo.name).find()) {
                        return packageInfo.packageName + ">" + activityInfo.name;
                    }
                }
            }
        }
        return "";
    }

    private static String GetAuthority(Context context) {
        if (authority == null) {
            try {
                ProviderInfo[] providerInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 8).providers;
                if (providerInfoArr != null) {
                    for (ProviderInfo providerInfo : providerInfoArr) {
                        String str = providerInfo.name;
                        if (str != null && providerInfo.packageName != null && providerInfo.authority != null && str.equals(NativeShareContentProvider.class.getName()) && providerInfo.packageName.equals(context.getPackageName()) && providerInfo.authority.length() > 0) {
                            authority = providerInfo.authority;
                            break;
                        }
                    }
                }
            } catch (Exception e) {
                LogInstrumentation.e("Unity", "Exception:", e);
            }
        }
        return authority;
    }

    public static void GrantURIPermissionsToShareIntentTargets(Context context, List<ResolveInfo> list, ArrayList<Uri> arrayList) {
        try {
            for (int size = list.size() - 1; size >= 0; size--) {
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    context.grantUriPermission(list.get(size).activityInfo.packageName, arrayList.get(size2), 1);
                }
            }
        } catch (Exception e) {
            LogInstrumentation.e("Unity", "NativeShare couldn't call grantUriPermission:", e);
        }
    }

    private static boolean IsUnityInLandscapeMode(Activity activity) {
        return activity.getResources().getConfiguration().orientation == 2;
    }

    private static boolean IsXiaomiOrMIUI() throws Throwable {
        int i = isXiaomiOrMIUI;
        if (i > 0) {
            return true;
        }
        if (i < 0) {
            return false;
        }
        if ("xiaomi".equalsIgnoreCase(Build.MANUFACTURER)) {
            isXiaomiOrMIUI = 1;
            return true;
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.miui.ui.version.name").getInputStream()), 1024);
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null || line.length() <= 0) {
                        isXiaomiOrMIUI = -1;
                        try {
                            bufferedReader2.close();
                        } catch (Exception unused) {
                        }
                        return false;
                    }
                    isXiaomiOrMIUI = 1;
                    try {
                        bufferedReader2.close();
                    } catch (Exception unused2) {
                    }
                    return true;
                } catch (Exception unused3) {
                    bufferedReader = bufferedReader2;
                    isXiaomiOrMIUI = -1;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused4) {
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused5) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused6) {
        }
    }

    public static void Share(Context context, NativeShareResultReceiver nativeShareResultReceiver, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String str, String str2, String str3) {
        if (strArr3.length > 0 && GetAuthority(context) == null) {
            LogInstrumentation.e("Unity", "Can't find ContentProvider, share not possible!");
            nativeShareResultReceiver.OnShareCompleted(2, "");
            return;
        }
        shareResultReceiver = nativeShareResultReceiver;
        Bundle bundle = new Bundle();
        bundle.putString(NativeShareFragment.SUBJECT_ID, str);
        bundle.putString(NativeShareFragment.TEXT_ID, str2);
        bundle.putString(NativeShareFragment.TITLE_ID, str3);
        bundle.putStringArrayList(NativeShareFragment.FILES_ID, ConvertArrayToArrayList(strArr3));
        bundle.putStringArrayList(NativeShareFragment.MIMES_ID, ConvertArrayToArrayList(strArr4));
        bundle.putStringArrayList(NativeShareFragment.EMAIL_RECIPIENTS_ID, ConvertArrayToArrayList(strArr5));
        bundle.putStringArrayList(NativeShareFragment.TARGET_PACKAGE_ID, ConvertArrayToArrayList(strArr));
        bundle.putStringArrayList(NativeShareFragment.TARGET_CLASS_ID, ConvertArrayToArrayList(strArr2));
        boolean z = true;
        boolean z2 = alwaysUseCustomShareDialog || strArr.length > 1;
        if (!z2 && nativeShareResultReceiver.HasManagedCallback() && "huawei".equalsIgnoreCase(Build.MANUFACTURER)) {
            z2 = true;
        }
        if (z2 || !IsXiaomiOrMIUI() || (Build.VERSION.SDK_INT != 30 && !IsUnityInLandscapeMode((Activity) context))) {
            z = z2;
        }
        if (!z) {
            LogInstrumentation.d("Unity", "Creating standard share dialog");
            NativeShareFragment nativeShareFragment = new NativeShareFragment();
            nativeShareFragment.setArguments(bundle);
            ((Activity) context).getFragmentManager().beginTransaction().add(0, nativeShareFragment).commit();
            return;
        }
        LogInstrumentation.d("Unity", "Creating custom share dialog");
        Intent intent = new Intent(context, (Class<?>) NativeShareCustomShareDialogActivity.class);
        intent.putExtras(bundle);
        intent.setFlags(1073741824);
        context.startActivity(intent);
    }

    public static boolean TargetExists(Context context, String str, String str2) {
        try {
            if (str2.length() == 0) {
                context.getPackageManager().getPackageInfo(str, 0);
                return true;
            }
            ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(str, 1).activities;
            if (activityInfoArr != null) {
                for (ActivityInfo activityInfo : activityInfoArr) {
                    if (activityInfo.name.equals(str2)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }
}

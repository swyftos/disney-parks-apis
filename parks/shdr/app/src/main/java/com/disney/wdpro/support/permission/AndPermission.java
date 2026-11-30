package com.disney.wdpro.support.permission;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import com.disney.wdpro.support.permission.action.Request;
import com.disney.wdpro.support.permission.action.SettingService;
import com.disney.wdpro.support.permission.setting.PermissionSetting;
import com.disney.wdpro.support.permission.source.AppActivitySource;
import com.disney.wdpro.support.permission.source.ContextSource;
import com.disney.wdpro.support.permission.source.FragmentSource;
import com.disney.wdpro.support.permission.source.Source;
import com.disney.wdpro.support.permission.source.SupportFragmentSource;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AndPermission {
    private static final RequestFactory FACTORY = new MarshmallowRequestFactory();

    private static class MarshmallowRequestFactory implements RequestFactory {
        private MarshmallowRequestFactory() {
        }

        @Override // com.disney.wdpro.support.permission.AndPermission.RequestFactory
        public Request create(Source source) {
            return new MarshmallowRequest(source);
        }
    }

    private interface RequestFactory {
        Request create(Source source);
    }

    private AndPermission() {
    }

    public static boolean hasAlwaysDeniedPermission(Activity activity, List<String> list) {
        return hasAlwaysDeniedPermission(new AppActivitySource(activity), list);
    }

    public static boolean hasAlwaysDeniedPermission(Activity activity, String... strArr) {
        return hasAlwaysDeniedPermission(new AppActivitySource(activity), strArr);
    }

    public static boolean hasAlwaysDeniedPermission(Fragment fragment, List<String> list) {
        return hasAlwaysDeniedPermission(new FragmentSource(fragment), list);
    }

    public static boolean hasAlwaysDeniedPermission(Fragment fragment, String... strArr) {
        return hasAlwaysDeniedPermission(new FragmentSource(fragment), strArr);
    }

    public static boolean hasAlwaysDeniedPermission(Context context, List<String> list) {
        return hasAlwaysDeniedPermission(new ContextSource(context), list);
    }

    public static boolean hasAlwaysDeniedPermission(Context context, String... strArr) {
        return hasAlwaysDeniedPermission(new ContextSource(context), strArr);
    }

    public static boolean hasAlwaysDeniedPermission(androidx.fragment.app.Fragment fragment, List<String> list) {
        return hasAlwaysDeniedPermission(new SupportFragmentSource(fragment), list);
    }

    public static boolean hasAlwaysDeniedPermission(androidx.fragment.app.Fragment fragment, String... strArr) {
        return hasAlwaysDeniedPermission(new SupportFragmentSource(fragment), strArr);
    }

    private static boolean hasAlwaysDeniedPermission(Source source, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!source.isShowRationalePermission(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasAlwaysDeniedPermission(Source source, String... strArr) {
        for (String str : strArr) {
            if (!source.isShowRationalePermission(str)) {
                return true;
            }
        }
        return false;
    }

    public static SettingService permissionSetting(Activity activity) {
        return new PermissionSetting(new AppActivitySource(activity));
    }

    public static SettingService permissionSetting(Fragment fragment) {
        return new PermissionSetting(new FragmentSource(fragment));
    }

    public static SettingService permissionSetting(Context context) {
        return new PermissionSetting(new ContextSource(context));
    }

    public static SettingService permissionSetting(androidx.fragment.app.Fragment fragment) {
        return new PermissionSetting(new SupportFragmentSource(fragment));
    }

    public static Request with(Activity activity) {
        return FACTORY.create(new AppActivitySource(activity));
    }

    public static Request with(Fragment fragment) {
        return FACTORY.create(new FragmentSource(fragment));
    }

    public static Request with(Context context) {
        return FACTORY.create(new ContextSource(context));
    }

    public static Request with(androidx.fragment.app.Fragment fragment) {
        return FACTORY.create(new SupportFragmentSource(fragment));
    }
}

package com.disney.wdpro.commons.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.dlog.DLog;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppVersionUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Mockable
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016J\u001a\u0010\r\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016J\u001c\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commons/utils/AppVersionUtils;", "", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "(Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "clearVersionNamePattern", "Ljava/util/regex/Pattern;", "versionNamePattern", "greaterThanAppVersion", "", "requiredVersion", "", "defaultValue", "lowerThanAppVersion", "shouldShowForAppVersion", "minAppVersion", "maxAppVersion", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public class AppVersionUtils {
    private static final String EMPTY_STRING = "";
    private static final String REGEX_CLEAR_VERSION_NAME = "([^0-9.])";
    private static final String REGEX_DOT = "\\.";
    private static final String VERSION_NAME_STRING_PATTERN = "(?!\\.)(\\d+(\\.\\d+)+)(?:[-nr]+)?(?![\\d.])";
    private final Pattern clearVersionNamePattern;
    private final ParkAppConfiguration parkAppConfiguration;
    private final Pattern versionNamePattern;

    @Inject
    public AppVersionUtils(ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        this.parkAppConfiguration = parkAppConfiguration;
        Pattern patternCompile = Pattern.compile(VERSION_NAME_STRING_PATTERN);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(VERSION_NAME_STRING_PATTERN)");
        this.versionNamePattern = patternCompile;
        Pattern patternCompile2 = Pattern.compile(REGEX_CLEAR_VERSION_NAME);
        Intrinsics.checkNotNullExpressionValue(patternCompile2, "compile(REGEX_CLEAR_VERSION_NAME)");
        this.clearVersionNamePattern = patternCompile2;
    }

    public boolean lowerThanAppVersion(String requiredVersion, boolean defaultValue) {
        List listEmptyList;
        List listEmptyList2;
        String appVersionName = this.parkAppConfiguration.getAppVersionName();
        String str = requiredVersion;
        if (str == null || str.length() == 0) {
            return defaultValue;
        }
        if (!this.versionNamePattern.matcher(str).matches()) {
            return false;
        }
        String strReplaceAll = this.clearVersionNamePattern.matcher(str).replaceAll("");
        String strReplaceAll2 = this.clearVersionNamePattern.matcher(appVersionName).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "requiredVersionNumber");
        List listSplit = new Regex(REGEX_DOT).split(strReplaceAll, 0);
        if (!listSplit.isEmpty()) {
            ListIterator listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        Object[] array = listEmptyList.toArray(new String[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        Intrinsics.checkNotNullExpressionValue(strReplaceAll2, "appVersion");
        List listSplit2 = new Regex(REGEX_DOT).split(strReplaceAll2, 0);
        if (!listSplit2.isEmpty()) {
            ListIterator listIterator2 = listSplit2.listIterator(listSplit2.size());
            while (true) {
                if (listIterator2.hasPrevious()) {
                    if (((String) listIterator2.previous()).length() != 0) {
                        listEmptyList2 = CollectionsKt.take(listSplit2, listIterator2.nextIndex() + 1);
                        break;
                    }
                } else {
                    listEmptyList2 = CollectionsKt.emptyList();
                    break;
                }
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
            break;
        }
        Object[] array2 = listEmptyList2.toArray(new String[0]);
        Intrinsics.checkNotNull(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr2 = (String[]) array2;
        Boolean boolValueOf = null;
        int length = 0;
        while (strArr.length > length && strArr2.length > length) {
            try {
                int i = Integer.parseInt(strArr[length]);
                int i2 = Integer.parseInt(strArr2[length]);
                if (i == i2) {
                    length++;
                } else {
                    boolValueOf = Boolean.valueOf(i < i2);
                    length = strArr.length;
                }
            } catch (NumberFormatException e) {
                DLog.e("Error parsing Vendomatic required version", e);
                boolValueOf = false;
            }
        }
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(strArr.length <= strArr2.length);
        }
        return boolValueOf.booleanValue();
    }

    public boolean greaterThanAppVersion(String requiredVersion, boolean defaultValue) {
        String str = requiredVersion;
        if (str == null || str.length() == 0) {
            return defaultValue;
        }
        if (!this.versionNamePattern.matcher(str).matches()) {
            return false;
        }
        if (lowerThanAppVersion(requiredVersion, false)) {
            String appVersionName = this.parkAppConfiguration.getAppVersionName();
            Intrinsics.checkNotNullExpressionValue(appVersionName, "parkAppConfiguration.appVersionName");
            if (!Intrinsics.areEqual(requiredVersion, StringsKt.split$default(appVersionName, new String[]{"-"}, false, 0, 6, (Object) null).get(0))) {
                return false;
            }
        }
        return true;
    }

    public boolean shouldShowForAppVersion(String minAppVersion, String maxAppVersion) {
        return lowerThanAppVersion(minAppVersion, false) && (maxAppVersion == null || greaterThanAppVersion(maxAppVersion, false));
    }
}

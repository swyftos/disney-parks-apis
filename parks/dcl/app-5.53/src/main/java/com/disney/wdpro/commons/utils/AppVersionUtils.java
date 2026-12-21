package com.disney.wdpro.commons.utils;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.dlog.DLog;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: compiled from: AppVersionUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commons/utils/AppVersionUtils;", "", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "", "requiredVersion", "", "defaultValue", "lowerThanAppVersion", "(Ljava/lang/String;Z)Z", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "Ljava/util/regex/Pattern;", "versionNamePattern", "Ljava/util/regex/Pattern;", "clearVersionNamePattern", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAppVersionUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppVersionUtils.kt\ncom/disney/wdpro/commons/utils/AppVersionUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,102:1\n731#2,9:103\n731#2,9:114\n37#3,2:112\n37#3,2:123\n*S KotlinDebug\n*F\n+ 1 AppVersionUtils.kt\ncom/disney/wdpro/commons/utils/AppVersionUtils\n*L\n43#1:103,9\n44#1:114,9\n43#1:112,2\n44#1:123,2\n*E\n"})
public class AppVersionUtils {
    private final Pattern clearVersionNamePattern;
    private final ParkAppConfiguration parkAppConfiguration;
    private final Pattern versionNamePattern;

    @Inject
    public AppVersionUtils(ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        this.parkAppConfiguration = parkAppConfiguration;
        Pattern patternCompile = Pattern.compile("(?!\\.)(\\d+(\\.\\d+)+)(?:[-nr]+)?(?![\\d.])");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(VERSION_NAME_STRING_PATTERN)");
        this.versionNamePattern = patternCompile;
        Pattern patternCompile2 = Pattern.compile("([^0-9.])");
        Intrinsics.checkNotNullExpressionValue(patternCompile2, "compile(REGEX_CLEAR_VERSION_NAME)");
        this.clearVersionNamePattern = patternCompile2;
    }

    public boolean lowerThanAppVersion(String requiredVersion, boolean defaultValue) {
        List listEmptyList;
        List listEmptyList2;
        String appVersionName = this.parkAppConfiguration.getAppVersionName();
        if (requiredVersion == null || requiredVersion.length() == 0) {
            return defaultValue;
        }
        if (!this.versionNamePattern.matcher(requiredVersion).matches()) {
            return false;
        }
        String strReplaceAll = this.clearVersionNamePattern.matcher(requiredVersion).replaceAll("");
        String strReplaceAll2 = this.clearVersionNamePattern.matcher(appVersionName).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "requiredVersionNumber");
        List listSplit = new Regex("\\.").split(strReplaceAll, 0);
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
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        Intrinsics.checkNotNullExpressionValue(strReplaceAll2, "appVersion");
        List listSplit2 = new Regex("\\.").split(strReplaceAll2, 0);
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
        String[] strArr2 = (String[]) listEmptyList2.toArray(new String[0]);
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
                boolValueOf = Boolean.FALSE;
            }
        }
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(strArr.length <= strArr2.length);
        }
        return boolValueOf.booleanValue();
    }
}

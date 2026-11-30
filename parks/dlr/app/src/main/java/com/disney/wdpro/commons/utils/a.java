package com.disney.wdpro.commons.utils;

import com.disney.wdpro.commercecheckout.util.StringUtils;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.Regex;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u000f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commons/utils/a;", "", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/commons/n;)V", "", "requiredVersion", "", "defaultValue", "b", "(Ljava/lang/String;Z)Z", "a", "minAppVersion", "maxAppVersion", "c", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/disney/wdpro/commons/n;", "Ljava/util/regex/Pattern;", "versionNamePattern", "Ljava/util/regex/Pattern;", "clearVersionNamePattern", "Companion", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppVersionUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppVersionUtils.kt\ncom/disney/wdpro/commons/utils/AppVersionUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,102:1\n739#2,9:103\n739#2,9:114\n37#3,2:112\n37#3,2:123\n*S KotlinDebug\n*F\n+ 1 AppVersionUtils.kt\ncom/disney/wdpro/commons/utils/AppVersionUtils\n*L\n43#1:103,9\n44#1:114,9\n43#1:112,2\n44#1:123,2\n*E\n"})
public final class a {

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private static final String REGEX_CLEAR_VERSION_NAME = "([^0-9.])";

    @NotNull
    private static final String REGEX_DOT = "\\.";

    @NotNull
    private static final String VERSION_NAME_STRING_PATTERN = "(?!\\.)(\\d+(\\.\\d+)+)(?:[-nr]+)?(?![\\d.])";

    @NotNull
    private final Pattern clearVersionNamePattern;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @NotNull
    private final Pattern versionNamePattern;

    @Inject
    public a(@NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.parkAppConfiguration = nVar;
        Pattern patternCompile = Pattern.compile(VERSION_NAME_STRING_PATTERN);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this.versionNamePattern = patternCompile;
        Pattern patternCompile2 = Pattern.compile(REGEX_CLEAR_VERSION_NAME);
        Intrinsics.checkNotNullExpressionValue(patternCompile2, "compile(...)");
        this.clearVersionNamePattern = patternCompile2;
    }

    public final boolean a(@Nullable String requiredVersion, boolean defaultValue) {
        if (requiredVersion == null || requiredVersion.length() == 0) {
            return defaultValue;
        }
        if (!this.versionNamePattern.matcher(requiredVersion).matches()) {
            return false;
        }
        if (!b(requiredVersion, false)) {
            return true;
        }
        String strF = this.parkAppConfiguration.f();
        Intrinsics.checkNotNullExpressionValue(strF, "getAppVersionName(...)");
        return Intrinsics.areEqual(requiredVersion, StringsKt.split$default((CharSequence) strF, new String[]{StringUtils.DASH_SYMBOL}, false, 0, 6, (Object) null).get(0));
    }

    public final boolean b(@Nullable String requiredVersion, boolean defaultValue) {
        List listEmptyList;
        List listEmptyList2;
        String strF = this.parkAppConfiguration.f();
        if (requiredVersion == null || requiredVersion.length() == 0) {
            return defaultValue;
        }
        if (!this.versionNamePattern.matcher(requiredVersion).matches()) {
            return false;
        }
        String strReplaceAll = this.clearVersionNamePattern.matcher(requiredVersion).replaceAll("");
        String strReplaceAll2 = this.clearVersionNamePattern.matcher(strF).replaceAll("");
        Intrinsics.checkNotNull(strReplaceAll);
        List<String> listSplit = new Regex("\\.").split(strReplaceAll, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        Intrinsics.checkNotNull(strReplaceAll2);
        List<String> listSplit2 = new Regex("\\.").split(strReplaceAll2, 0);
        if (!listSplit2.isEmpty()) {
            ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    listEmptyList2 = CollectionsKt.emptyList();
                    break;
                }
                if (listIterator2.previous().length() != 0) {
                    listEmptyList2 = CollectionsKt.take(listSplit2, listIterator2.nextIndex() + 1);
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
            } catch (NumberFormatException unused) {
                boolValueOf = Boolean.FALSE;
            }
        }
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(strArr.length <= strArr2.length);
        }
        return boolValueOf.booleanValue();
    }

    public final boolean c(@Nullable String minAppVersion, @Nullable String maxAppVersion) {
        return b(minAppVersion, false) && (maxAppVersion == null || a(maxAppVersion, false));
    }
}

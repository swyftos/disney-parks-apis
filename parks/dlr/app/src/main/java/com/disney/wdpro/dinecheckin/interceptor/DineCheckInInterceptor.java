package com.disney.wdpro.dinecheckin.interceptor;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.w;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/interceptor/DineCheckInInterceptor;", "Lcom/disney/wdpro/httpclient/w;", "", "timeMachineHeaderValue", "<init>", "(Ljava/lang/String;)V", "fullPath", "", "isTimeMachineHeaderRequired", "(Ljava/lang/String;)Z", "isValidDate", "Lcom/disney/wdpro/httpclient/d0;", "request", "", "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "Lcom/disney/wdpro/httpclient/f0;", "p0", "(Lcom/disney/wdpro/httpclient/f0;)V", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "Ljava/lang/String;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineCheckInInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineCheckInInterceptor.kt\ncom/disney/wdpro/dinecheckin/interceptor/DineCheckInInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n774#2:51\n865#2,2:52\n*S KotlinDebug\n*F\n+ 1 DineCheckInInterceptor.kt\ncom/disney/wdpro/dinecheckin/interceptor/DineCheckInInterceptor\n*L\n39#1:51\n39#1:52,2\n*E\n"})
public final class DineCheckInInterceptor implements w {
    public static final int $stable = 0;

    @NotNull
    private static final String HEADER_TIME_MACHINE = "x-disney-internal-time-machine";

    @NotNull
    private static final String SLASH_SEPARATOR = "/";

    @NotNull
    private final String timeMachineHeaderValue;

    @NotNull
    private static final String DINE_SELF_CHECK_IN = "svc";

    @NotNull
    private static final List<String> INTERCEPTING_PATHS = CollectionsKt.listOf(DINE_SELF_CHECK_IN);

    /* JADX WARN: Illegal instructions before constructor call */
    public DineCheckInInterceptor() {
        String str = null;
        this(str, 1, str);
    }

    private final boolean isTimeMachineHeaderRequired(String fullPath) {
        if (fullPath == null || fullPath.length() == 0) {
            return false;
        }
        List listSplit$default = StringsKt.split$default(fullPath, new String[]{SLASH_SEPARATOR}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!(((String) obj).length() == 0)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.contains(INTERCEPTING_PATHS, (String) CollectionsKt.firstOrNull(CollectionsKt.toList(arrayList)));
    }

    private final boolean isValidDate(String str) {
        return new Regex("^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}(:\\d{2})?$").matches(str);
    }

    public void intercept(@Nullable f0<?> p0) {
    }

    public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
        super/*com.disney.wdpro.httpclient.g0*/.interceptException(iOException);
    }

    public boolean interceptResponse(int p0) {
        return false;
    }

    public /* bridge */ /* synthetic */ void responseBodyEnd() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyEnd();
    }

    public /* bridge */ /* synthetic */ void responseBodyStart() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyStart();
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    public DineCheckInInterceptor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "timeMachineHeaderValue");
        this.timeMachineHeaderValue = str;
    }

    public void intercept(@Nullable d0<?> request) {
        URL urlI;
        if (isTimeMachineHeaderRequired((request == null || (urlI = request.i()) == null) ? null : urlI.getPath()) && isValidDate(this.timeMachineHeaderValue) && request != null) {
            request.k(HEADER_TIME_MACHINE, this.timeMachineHeaderValue);
        }
    }

    public /* synthetic */ DineCheckInInterceptor(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }
}

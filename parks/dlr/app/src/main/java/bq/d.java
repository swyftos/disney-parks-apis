package bq;

import android.content.Context;
import com.disney.wdpro.fnb.commons.h;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lbq/d;", "Lbq/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", StringUtils.EMPTY, "resId", StringUtils.EMPTY, "m", "(I)Ljava/lang/String;", "placeHolder", "n", "(ILjava/lang/String;)Ljava/lang/String;", "f", "()Ljava/lang/String;", "d", "e", "j", "h", "b", "c", "g", "i", "l", "k", "Lcq/b;", "result", "a", "(Lcq/b;)Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements c {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final String m(int resId) {
        String string = this.context.getString(resId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final String n(int resId, String placeHolder) {
        String string = this.context.getString(resId, placeHolder);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // bq.c
    @NotNull
    public String a(@NotNull cq.b result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return n(h.location_validator_breadcrumb_dispatch_result, result.toString());
    }

    @Override // bq.c
    @NotNull
    public String b() {
        return m(h.location_validator_breadcrumb_unable_to_get_location);
    }

    @Override // bq.c
    @NotNull
    public String c() {
        return m(h.location_validator_breadcrumb_get_last_known_location);
    }

    @Override // bq.c
    @NotNull
    public String d() {
        return m(h.location_validator_breadcrumb_location_update_received);
    }

    @Override // bq.c
    @NotNull
    public String e() {
        return m(h.location_validator_breadcrumb_location_update_timer_started);
    }

    @Override // bq.c
    @NotNull
    public String f() {
        return m(h.location_validator_breadcrumb_register_to_location_updates);
    }

    @Override // bq.c
    @NotNull
    public String g() {
        return m(h.location_validator_breadcrumb_location_disabled);
    }

    @Override // bq.c
    @NotNull
    public String h() {
        return m(h.location_validator_breadcrumb_location_update_timer_over);
    }

    @Override // bq.c
    @NotNull
    public String i() {
        return m(h.location_validator_breadcrumb_too_far);
    }

    @Override // bq.c
    @NotNull
    public String j() {
        return m(h.location_validator_breadcrumb_location_update_timer_stopped);
    }

    @Override // bq.c
    @NotNull
    public String k() {
        return m(h.location_validator_breadcrumb_location_in_range);
    }

    @Override // bq.c
    @NotNull
    public String l() {
        return m(h.location_validator_breadcrumb_precise_location_disabled);
    }
}

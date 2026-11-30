package ux;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0003H&¢\u0006\u0004\b\u001d\u0010\fJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020\rH&¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0011H&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0003H&¢\u0006\u0004\b&\u0010\fJ\u000f\u0010'\u001a\u00020\u0003H&¢\u0006\u0004\b'\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006(À\u0006\u0001"}, d2 = {"Lux/f;", "", "Lkotlin/Function0;", "", "navigationListener", "b", "(Lkotlin/jvm/functions/Function0;)V", "", "title", "setHeaderTitle", "(Ljava/lang/CharSequence;)V", "g", "()V", "", "show", "f", "(Z)V", "", "message", "tag", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "withRetry", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/c$c;ZLcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "listener", "d", "a", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "h", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "currentState", "c", "(Z)Z", "w", "()Ljava/lang/String;", "m", "s", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface f {
    void a();

    void b(Function0<Unit> navigationListener);

    boolean c(boolean currentState);

    void d(Function0<Unit> listener);

    void e(String message, String title, String tag, com.disney.wdpro.support.dialog.c.c hierarchy, boolean withRetry, ErrorBannerFragment.d errorBannerListener);

    void f(boolean show);

    void g();

    SnowballHeader h();

    void m();

    void s();

    void setHeaderTitle(CharSequence title);

    String w();
}

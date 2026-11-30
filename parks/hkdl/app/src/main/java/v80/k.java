package v80;

import android.view.View;
import android.widget.ImageView;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.squareup.picasso.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroid/view/View;", "vw", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "", "c", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "", "imageUrl", "Landroid/widget/ImageView;", "imgvw", "", "placeholder", "a", "(Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;)V", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class k {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"v80/k$a", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends com.disney.wdpro.support.views.n {
        final /* synthetic */ ActionHandler $actionHandler;
        final /* synthetic */ CTA $cta;

        a(ActionHandler actionHandler, CTA cta) {
            this.$actionHandler = actionHandler;
            this.$cta = cta;
        }

        @Override // com.disney.wdpro.support.views.n
        public void onDebouncedClick(View v) {
            this.$actionHandler.handleAction(this.$cta.getAction(), this.$cta.getAnalytics());
        }
    }

    public static final void a(String str, ImageView imageView, Integer num) {
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(imageView, "imgvw");
        if (StringsKt.isBlank(str)) {
            return;
        }
        c0 c0VarL = com.squareup.picasso.v.h().l(str);
        if (num != null) {
            c0VarL.o(num.intValue());
        }
        c0VarL.i(imageView);
    }

    public static /* synthetic */ void b(String str, ImageView imageView, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        a(str, imageView, num);
    }

    public static final void c(View view, CTA cta, ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(view, "vw");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        view.setOnClickListener(new a(actionHandler, cta));
    }
}

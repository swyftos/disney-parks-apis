package q40;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.r0;
import b50.x;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00014B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00065"}, d2 = {"Lq40/a;", "Lq40/d;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lu50/b;", "", "<init>", "()V", "", "showLoading", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "Ljava/util/Date;", APIConstants.UrlParams.DATE, "b0", "(Ljava/util/Date;)V", "", "dateInitialized", "Z", "Lz40/a;", "viewModel", "Lz40/a;", "Lb50/x;", "binding$delegate", "Ly40/d;", "u2", "()Lb50/x;", "binding", "Lx40/e;", "recommenderThemer", "Lx40/e;", "v2", "()Lx40/e;", "setRecommenderThemer", "(Lx40/e;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewDatePickerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewDatePickerFragment.kt\ncom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewDatePickerFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n295#2,2:322\n295#2,2:324\n13805#3:326\n13806#3:328\n1#4:327\n*S KotlinDebug\n*F\n+ 1 PeekViewDatePickerFragment.kt\ncom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewDatePickerFragment\n*L\n132#1:322,2\n138#1:324,2\n150#1:326\n150#1:328\n*E\n"})
public final class a extends d implements ErrorBannerFragment.d, u50.b {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private boolean dateInitialized;
    private z40.a viewModel;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(a.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/ItineraryCalendarPopupMenuBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, x> {
        public static final b INSTANCE = new b();

        b() {
            super(1, x.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/ItineraryCalendarPopupMenuBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return x.a(view);
        }
    }

    private final void showLoading() {
        u2().calendarMainBody.setVisibility(8);
        u2().errorSegment.setVisibility(8);
        u2().loadingAnimation.setVisibility(0);
    }

    private final x u2() {
        return (x) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    @Override // u50.b
    public void b0(Date date) {
        r0<String> r0VarB1;
        String str;
        List listSplit$default;
        r0<Long> r0VarY1;
        Intrinsics.checkNotNullParameter(date, APIConstants.UrlParams.DATE);
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarY1 = aVar.y1()) != null) {
            Long l = (Long) r0VarY1.getValue();
            long time = date.getTime();
            if (l != null && l.longValue() == time) {
                if (this.dateInitialized) {
                    return;
                }
                this.dateInitialized = true;
                return;
            }
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 != null) {
            aVar2.J1(date);
        }
        this.dateInitialized = true;
        new LinkedHashMap();
        v2();
        z40.a aVar3 = this.viewModel;
        if (aVar3 != null && (r0VarB1 = aVar3.B1()) != null && (str = (String) r0VarB1.getValue()) != null && (listSplit$default = StringsKt.split$default(str, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null)) != null) {
        }
        throw null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.l*/.onActivityCreated(savedInstanceState);
        TextView textView = u2().popupDialogActivityTitle;
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    @Override // q40.d
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) {
    }

    @Override // q40.d
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        showLoading();
        new Bundle();
        v2();
        throw null;
    }

    public final x40.e v2() {
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }
}

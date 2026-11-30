package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.cta;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base.SelfEncodeBaseActivity;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.ResortCallToAction;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.anim.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\f\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/cta/SelfEncodeCTA;", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/ResortCallToAction;", "context", "Landroid/content/Context;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "onCTATap", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/service/model/resort/ResortItem;Lkotlin/jvm/functions/Function0;)V", "iconResource", "", "textResource", "text", "", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelfEncodeCTA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfEncodeCTA.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/cta/SelfEncodeCTA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class SelfEncodeCTA extends ResortCallToAction {

    @NotNull
    private final Context context;

    @NotNull
    private final Function0<Unit> onCTATap;

    @Nullable
    private final ResortItem resortItem;

    public SelfEncodeCTA(@NotNull Context context, @Nullable ResortItem resortItem, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "onCTATap");
        this.context = context;
        this.resortItem = resortItem;
        this.onCTATap = function0;
    }

    @NotNull
    public NavigationEntry<?> getNavigationEntry() {
        ResortItem resortItem = this.resortItem;
        String reservationNumber = resortItem != null ? resortItem.getReservationNumber() : null;
        this.onCTATap.invoke();
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(SelfEncodeBaseActivity.INSTANCE.createIntentForReservation(this.context, reservationNumber, Boolean.FALSE)).withAnimations(new f()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    public int iconResource() {
        return R.drawable.room_access_icon;
    }

    @Nullable
    public String text(@Nullable Context context) {
        return addLineBreak(GlueTextUtilKt.asEServicesGlueText(context != null ? context.getString(textResource()) : null));
    }

    public int textResource() {
        return R.string.self_encode_cta;
    }
}

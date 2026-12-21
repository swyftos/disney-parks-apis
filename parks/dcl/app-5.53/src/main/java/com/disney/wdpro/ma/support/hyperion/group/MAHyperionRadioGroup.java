package com.disney.wdpro.ma.support.hyperion.group;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.disney.wdpro.ma.support.hyperion.R$layout;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import com.disney.wdpro.ma.view_commons.group_manager.MARadioGroupManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MAHyperionRadioGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0016B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton;", "getCheckedRadioIconButton", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton;", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "listener", "", "setOnCheckedChangeListener", "(Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;)V", "Lcom/disney/wdpro/ma/view_commons/group_manager/MARadioGroupManagerImpl;", "manager", "Lcom/disney/wdpro/ma/view_commons/group_manager/MARadioGroupManagerImpl;", "MAOnCheckedChangeListener", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionRadioGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionRadioGroup.kt\ncom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,246:1\n1#2:247\n1855#3,2:248\n*S KotlinDebug\n*F\n+ 1 MAHyperionRadioGroup.kt\ncom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup\n*L\n106#1:248,2\n*E\n"})
public final class MAHyperionRadioGroup extends LinearLayout {
    private final MARadioGroupManagerImpl manager;

    /* JADX INFO: compiled from: MAHyperionRadioGroup.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface MAOnCheckedChangeListener {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setOnCheckedChangeListener(MAOnCheckedChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public /* synthetic */ MAHyperionRadioGroup(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.manager = new MARadioGroupManagerImpl();
        LayoutInflater.from(context).inflate(R$layout.ma_layout_hyperion_radio_group, this);
        setOrientation(1);
    }

    public final MAHyperionRadioIconButton getCheckedRadioIconButton() {
        if (this.manager.getCheckedId() != -1) {
            return (MAHyperionRadioIconButton) findViewById(this.manager.getCheckedId());
        }
        return null;
    }
}

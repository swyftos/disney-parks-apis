package com.disney.wdpro.ma.accessibility.model;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MAAccessibleViewType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "()V", "Button", "Header", "Standard", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Button;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Header;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Standard;", "ma-accessibility_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MAAccessibleViewType implements MAViewAccessibilityExtensions {
    public /* synthetic */ MAAccessibleViewType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: MAAccessibleViewType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Header;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "()V", "ma-accessibility_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Header extends MAAccessibleViewType {
        public static final Header INSTANCE = new Header();

        private Header() {
            super(null);
        }
    }

    private MAAccessibleViewType() {
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public AccessibilityManager getAccessibilityManager(View view) {
        return MAViewAccessibilityExtensions.DefaultImpls.getAccessibilityManager(this, view);
    }

    public void setRoleDescription(View view, String str) {
        MAViewAccessibilityExtensions.DefaultImpls.setRoleDescription(this, view, str);
    }

    /* JADX INFO: compiled from: MAAccessibleViewType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Button;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "()V", "ma-accessibility_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Button extends MAAccessibleViewType {
        public static final Button INSTANCE = new Button();

        private Button() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MAAccessibleViewType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Standard;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "()V", "ma-accessibility_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Standard extends MAAccessibleViewType {
        public static final Standard INSTANCE = new Standard();

        private Standard() {
            super(null);
        }
    }
}

package com.disney.wdpro.ma.accessibility.model;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Header", "Button", "Standard", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Button;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Header;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Standard;", "ma-accessibility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MAAccessibleViewType implements MAViewAccessibilityExtensions {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Button;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "()V", "ma-accessibility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Button extends MAAccessibleViewType {
        public static final Button INSTANCE = new Button();

        private Button() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Header;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "()V", "ma-accessibility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Header extends MAAccessibleViewType {
        public static final Header INSTANCE = new Header();

        private Header() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType$Standard;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "()V", "ma-accessibility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Standard extends MAAccessibleViewType {
        public static final Standard INSTANCE = new Standard();

        private Standard() {
            super(null);
        }
    }

    public /* synthetic */ MAAccessibleViewType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(View view, String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public /* bridge */ AccessibilityManager getAccessibilityManager(View view) {
        return super.getAccessibilityManager(view);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public /* bridge */ void requestFocusOnLayout(View view) {
        super.requestFocusOnLayout(view);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public /* bridge */ void setAccessibilityClassName(View view, Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public /* bridge */ void setMAAccessibilityHeading(View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public /* bridge */ void setRoleDescription(View view, String str) {
        super.setRoleDescription(view, str);
    }

    private MAAccessibleViewType() {
    }
}

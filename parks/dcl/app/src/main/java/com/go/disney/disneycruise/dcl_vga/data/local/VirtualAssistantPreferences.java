package com.go.disney.disneycruise.dcl_vga.data.local;

import android.content.SharedPreferences;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VirtualAssistantPreferences.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/data/local/VirtualAssistantPreferences;", "", "Landroid/content/SharedPreferences;", "preferences", "<init>", "(Landroid/content/SharedPreferences;)V", "", "setIsDeeplinkPressed", "()V", "", "getOverrideShipName", "()Ljava/lang/String;", "Landroid/content/SharedPreferences;", "Companion", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVirtualAssistantPreferences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualAssistantPreferences.kt\ncom/go/disney/disneycruise/dcl_vga/data/local/VirtualAssistantPreferences\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,47:1\n39#2,12:48\n39#2,12:60\n*S KotlinDebug\n*F\n+ 1 VirtualAssistantPreferences.kt\ncom/go/disney/disneycruise/dcl_vga/data/local/VirtualAssistantPreferences\n*L\n14#1:48,12\n33#1:60,12\n*E\n"})
public final class VirtualAssistantPreferences {
    private final SharedPreferences preferences;

    @Inject
    public VirtualAssistantPreferences(@Named("VirtualAssistantPreferences") SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.preferences = preferences;
    }

    public final void setIsDeeplinkPressed() {
        try {
            SharedPreferences.Editor editorEdit = this.preferences.edit();
            editorEdit.putBoolean("isVGADeeplinkPressed", true);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final String getOverrideShipName() {
        try {
            return this.preferences.getString("overrideShipName", null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

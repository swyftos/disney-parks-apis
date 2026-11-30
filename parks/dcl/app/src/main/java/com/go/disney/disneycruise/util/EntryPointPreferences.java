package com.go.disney.disneycruise.util;

import android.content.SharedPreferences;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.mam.element.MamPrefsIQ;

/* JADX INFO: compiled from: EntryPointPreferences.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R$\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/util/EntryPointPreferences;", "", "Landroid/content/SharedPreferences;", MamPrefsIQ.ELEMENT, "<init>", "(Landroid/content/SharedPreferences;)V", "Landroid/content/SharedPreferences;", "", "value", "getEntryPointStatus", "()Z", "setEntryPointStatus", "(Z)V", "entryPointStatus", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryPointPreferences {
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    @Inject
    public EntryPointPreferences(@Named("entryPointPreferences") SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
    }

    public final boolean getEntryPointStatus() {
        return this.prefs.getBoolean("entryPointStatus", false);
    }

    public final void setEntryPointStatus(boolean z) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean("entryPointStatus", z);
        editorEdit.apply();
    }
}

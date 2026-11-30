package com.disney.wdpro.facilityui.fragments;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;

/* JADX INFO: loaded from: classes3.dex */
public class u3 {
    private final b navigationEntries;
    private final boolean showWayfindingEntryPoints;

    public static class a {
        private b navigationEntries;
        private boolean showWayfindingEntryPoints;

        public u3 c() {
            return new u3(this);
        }

        public a d(boolean z) {
            this.showWayfindingEntryPoints = z;
            return this;
        }

        public a e(b bVar) {
            this.navigationEntries = bVar;
            return this;
        }
    }

    public interface b {
        NavigationEntry a(String str, Context context, gp.q qVar, boolean z);
    }

    public b a() {
        return this.navigationEntries;
    }

    public boolean b() {
        return this.showWayfindingEntryPoints;
    }

    private u3(a aVar) {
        this.showWayfindingEntryPoints = aVar.showWayfindingEntryPoints;
        this.navigationEntries = aVar.navigationEntries;
    }
}

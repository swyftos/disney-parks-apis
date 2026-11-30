package com.disney.wdpro.android.mdx.application.di;

import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class td {

    class a implements com.disney.wdpro.wayfindingui.manager.b {
        final /* synthetic */ com.disney.wdpro.commons.n val$parkAppConfiguration;

        a(com.disney.wdpro.commons.n nVar) {
            this.val$parkAppConfiguration = nVar;
        }

        public int a() {
            return 45;
        }

        public boolean b() {
            return false;
        }

        public int c() {
            return 20;
        }

        public boolean d() {
            return false;
        }

        public boolean e() {
            return false;
        }

        public boolean f() {
            return false;
        }

        public String getDestinationCode() {
            return this.val$parkAppConfiguration.h();
        }
    }

    @Singleton
    com.disney.wdpro.wayfindingui.manager.b a(com.disney.wdpro.commons.n nVar) {
        return new a(nVar);
    }

    t90.c b(com.disney.wdpro.wayfindingui.maps.provider.google.c cVar) {
        return cVar;
    }
}

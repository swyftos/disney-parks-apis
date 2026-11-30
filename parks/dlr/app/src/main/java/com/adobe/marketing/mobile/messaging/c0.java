package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Message;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class c0 {
    private static final Map<String, Message> a = new HashMap();

    static class b implements Message {
        private final String a;
        private final MessagingExtension b;
        private final pd.m<pd.j> c;
        private final Map<String, Object> d;
        private boolean e;
        f0 f;

        private vd.g a(Map<String, Object> map, String str, Map<String, String> map2) {
            int iO = ae.b.o(map, "width", 100);
            int iO2 = ae.b.o(map, "maxWidth", Integer.MAX_VALUE);
            int iO3 = ae.b.o(map, "height", 100);
            vd.g.b bVarValueOf = vd.g.b.valueOf(ae.b.q(map, "verticalAlign", "center").toUpperCase());
            int iO4 = ae.b.o(map, "verticalInset", 0);
            vd.g.b bVarValueOf2 = vd.g.b.valueOf(ae.b.q(map, "horizontalAlign", "center").toUpperCase());
            int iO5 = ae.b.o(map, "horizontalInset", 0);
            vd.g.c cVarValueOf = vd.g.c.valueOf(ae.b.q(map, "displayAnimation", "none").toUpperCase());
            vd.g.c cVarValueOf2 = vd.g.c.valueOf(ae.b.q(map, "dismissAnimation", "none").toUpperCase());
            String strQ = ae.b.q(map, "backdropColor", "#FFFFFF");
            float fN = ae.b.n(map, "backdropOpacity", 0.0f);
            float fN2 = ae.b.n(map, "cornerRadius", 0.0f);
            boolean zL = ae.b.l(map, "uiTakeover", true);
            boolean zL2 = ae.b.l(map, "fitToContent", false);
            return new vd.g.a().e(str).r(iO).j(iO3).m(iO2).q(iO4).l(iO5).p(bVarValueOf).k(bVarValueOf2).h(cVarValueOf).g(cVarValueOf2).c(strQ).b(fN).f(fN2).o(zL).n(zL2).i(ae.b.s(map, "gestures", new HashMap())).a(map2).d();
        }

        public void c() {
            pd.m<pd.j> mVar = this.c;
            if (mVar != null) {
                mVar.dismiss();
            }
        }

        public boolean d() {
            return this.e;
        }

        void e(String str, MessagingEdgeEventType messagingEdgeEventType) {
            f0 f0Var = this.f;
            if (f0Var == null || ae.m.a(f0Var.e)) {
                ld.t.a("Messaging", "Message", "Unable to write event history event %s, proposition info is not available for message %s", messagingEdgeEventType != null ? messagingEdgeEventType.toString() : "'unknown'", this.a);
            } else {
                e0.a(this.f.e, messagingEdgeEventType, str);
            }
        }

        public void f() {
            pd.m<pd.j> mVar = this.c;
            if (mVar != null) {
                mVar.show();
            }
        }

        public void g(String str, MessagingEdgeEventType messagingEdgeEventType) {
            if (messagingEdgeEventType == null) {
                ld.t.a("Messaging", "Message", "Unable to send a proposition interaction, MessagingEdgeEventType was null.", new Object[0]);
                return;
            }
            f0 f0Var = this.f;
            if (f0Var == null) {
                ld.t.a("Messaging", "Message", "Unable to send a proposition interaction (%s), PropositionInfo is not found for message (%s)", messagingEdgeEventType.getPropositionEventType(), this.a);
                return;
            }
            if (this.b == null) {
                ld.t.a("Messaging", "Message", "Unable to send a proposition interaction (%s), MessagingExtension is not found for message (%s)", messagingEdgeEventType.getPropositionEventType(), this.a);
                return;
            }
            if (str == null) {
                str = "";
            }
            this.b.G(new g0(messagingEdgeEventType, str, f0Var, null, null).b());
        }

        @Override // com.adobe.marketing.mobile.Message
        public String getId() {
            return this.a;
        }

        void h() {
            if (this.c != null) {
                if (this.e) {
                    g(null, MessagingEdgeEventType.TRIGGER);
                }
                e(null, MessagingEdgeEventType.TRIGGER);
            }
        }

        private b(MessagingExtension messagingExtension, j0 j0Var, Map<String, String> map, f0 f0Var) throws IllegalStateException, p {
            this.e = true;
            this.b = messagingExtension;
            this.f = f0Var;
            pd.u uVarI = ld.k0.f().i();
            if (uVarI == null) {
                ld.t.f("Messaging", "Message", "The UIService is unavailable. Aborting in-app message creation.", new Object[0]);
                throw new IllegalStateException("The UIService is unavailable");
            }
            if (j0Var == null) {
                ld.t.a("Messaging", "Message", "Unable to create an in-app message, PropositionItem is null.", new Object[0]);
                throw new p("Required field: \"PropositionItem\" is null.");
            }
            this.a = j0Var.i();
            n0 n0VarK = j0Var.k();
            if (n0.INAPP != n0VarK) {
                ld.t.a("Messaging", "Message", "Required field \"schema\" is (%s) should be of type (%s).", n0VarK, "https://ns.adobe.com/personalization/message/in-app");
                throw new p("Required field: \"schema\" is not equal to \"https://ns.adobe.com/personalization/message/in-app\".");
            }
            k kVarG = j0Var.g();
            if (kVarG == null) {
                ld.t.a("Messaging", "Message", "In-app message proposition item data is null or empty.", new Object[0]);
                throw new p("Required field: in-app message proposition item \"data\" is null or empty.");
            }
            Map<String, Object> mapB = kVarG.b();
            this.d = mapB;
            ld.t.a("Messaging", "Message", ae.h.a(mapB) ? "No in-app message custom metadata found in the proposition payload." : "Found in-app message custom metadata in the proposition payload.", new Object[0]);
            try {
                String str = (String) kVarG.a();
                if (ae.m.a(str)) {
                    ld.t.f("Messaging", "Message", "Unable to create an in-app message, the html payload is null or empty.", new Object[0]);
                    throw new p("Required field: in-app message \"content\" is null or empty.");
                }
                this.c = uVarI.a(new pd.j(a(kVarG.c(), str, map), new x()), new ae.d());
            } catch (ClassCastException unused) {
                ld.t.f("Messaging", "Message", "Unable to create an in-app message, in-app message content is not of type String.", new Object[0]);
                throw new p("Required field: in-app message content is not of type String.");
            }
        }
    }

    private static class c {
        private static final c0 a = new c0();
    }

    private Message b(j0 j0Var) {
        if (j0Var == null) {
            return null;
        }
        for (Message message : a.values()) {
            if (message.getId().equals(j0Var.i())) {
                return message;
            }
        }
        return null;
    }

    static c0 c() {
        return c.a;
    }

    Message a(MessagingExtension messagingExtension, j0 j0Var, Map<String, String> map, f0 f0Var) throws IllegalStateException, p {
        Message messageB = b(j0Var);
        if (messageB != null) {
            return messageB;
        }
        b bVar = new b(messagingExtension, j0Var, map, f0Var);
        a.put(((pd.j) bVar.c.getInAppMessage()).getId(), bVar);
        return bVar;
    }

    Message d(String str) {
        if (ae.m.a(str)) {
            return null;
        }
        return a.get(str);
    }

    private c0() {
    }
}

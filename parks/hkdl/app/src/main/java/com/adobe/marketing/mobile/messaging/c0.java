package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Message;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class c0 {
    private static final Map<String, Message> a = new HashMap();

    static class b implements Message {
        private final String a;
        private final MessagingExtension b;
        private final id.m<id.j> c;
        private final Map<String, Object> d;
        private boolean e;
        f0 f;

        private od.g a(Map<String, Object> map, String str, Map<String, String> map2) {
            int iO = td.b.o(map, "width", 100);
            int iO2 = td.b.o(map, "maxWidth", Integer.MAX_VALUE);
            int iO3 = td.b.o(map, "height", 100);
            od.g.b bVarValueOf = od.g.b.valueOf(td.b.q(map, "verticalAlign", "center").toUpperCase());
            int iO4 = td.b.o(map, "verticalInset", 0);
            od.g.b bVarValueOf2 = od.g.b.valueOf(td.b.q(map, "horizontalAlign", "center").toUpperCase());
            int iO5 = td.b.o(map, "horizontalInset", 0);
            od.g.c cVarValueOf = od.g.c.valueOf(td.b.q(map, "displayAnimation", "none").toUpperCase());
            od.g.c cVarValueOf2 = od.g.c.valueOf(td.b.q(map, "dismissAnimation", "none").toUpperCase());
            String strQ = td.b.q(map, "backdropColor", "#FFFFFF");
            float fN = td.b.n(map, "backdropOpacity", 0.0f);
            float fN2 = td.b.n(map, "cornerRadius", 0.0f);
            boolean zL = td.b.l(map, "uiTakeover", true);
            boolean zL2 = td.b.l(map, "fitToContent", false);
            return new od.g.a().e(str).r(iO).j(iO3).m(iO2).q(iO4).l(iO5).p(bVarValueOf).k(bVarValueOf2).h(cVarValueOf).g(cVarValueOf2).c(strQ).b(fN).f(fN2).o(zL).n(zL2).i(td.b.s(map, "gestures", new HashMap())).a(map2).d();
        }

        public void c() {
            id.m<id.j> mVar = this.c;
            if (mVar != null) {
                mVar.dismiss();
            }
        }

        public boolean d() {
            return this.e;
        }

        void e(String str, MessagingEdgeEventType messagingEdgeEventType) {
            f0 f0Var = this.f;
            if (f0Var == null || td.m.a(f0Var.e)) {
                ed.t.a("Messaging", "Message", "Unable to write event history event %s, proposition info is not available for message %s", messagingEdgeEventType != null ? messagingEdgeEventType.toString() : "'unknown'", this.a);
            } else {
                e0.a(this.f.e, messagingEdgeEventType, str);
            }
        }

        public void f() {
            id.m<id.j> mVar = this.c;
            if (mVar != null) {
                mVar.show();
            }
        }

        public void g(String str, MessagingEdgeEventType messagingEdgeEventType) {
            if (messagingEdgeEventType == null) {
                ed.t.a("Messaging", "Message", "Unable to send a proposition interaction, MessagingEdgeEventType was null.", new Object[0]);
                return;
            }
            f0 f0Var = this.f;
            if (f0Var == null) {
                ed.t.a("Messaging", "Message", "Unable to send a proposition interaction (%s), PropositionInfo is not found for message (%s)", messagingEdgeEventType.getPropositionEventType(), this.a);
                return;
            }
            if (this.b == null) {
                ed.t.a("Messaging", "Message", "Unable to send a proposition interaction (%s), MessagingExtension is not found for message (%s)", messagingEdgeEventType.getPropositionEventType(), this.a);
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
            id.u uVarI = ed.k0.f().i();
            if (uVarI == null) {
                ed.t.f("Messaging", "Message", "The UIService is unavailable. Aborting in-app message creation.", new Object[0]);
                throw new IllegalStateException("The UIService is unavailable");
            }
            if (j0Var == null) {
                ed.t.a("Messaging", "Message", "Unable to create an in-app message, PropositionItem is null.", new Object[0]);
                throw new p("Required field: \"PropositionItem\" is null.");
            }
            this.a = j0Var.i();
            n0 n0VarK = j0Var.k();
            if (n0.INAPP != n0VarK) {
                ed.t.a("Messaging", "Message", "Required field \"schema\" is (%s) should be of type (%s).", n0VarK, "https://ns.adobe.com/personalization/message/in-app");
                throw new p("Required field: \"schema\" is not equal to \"https://ns.adobe.com/personalization/message/in-app\".");
            }
            k kVarG = j0Var.g();
            if (kVarG == null) {
                ed.t.a("Messaging", "Message", "In-app message proposition item data is null or empty.", new Object[0]);
                throw new p("Required field: in-app message proposition item \"data\" is null or empty.");
            }
            Map<String, Object> mapB = kVarG.b();
            this.d = mapB;
            ed.t.a("Messaging", "Message", td.h.a(mapB) ? "No in-app message custom metadata found in the proposition payload." : "Found in-app message custom metadata in the proposition payload.", new Object[0]);
            try {
                String str = (String) kVarG.a();
                if (td.m.a(str)) {
                    ed.t.f("Messaging", "Message", "Unable to create an in-app message, the html payload is null or empty.", new Object[0]);
                    throw new p("Required field: in-app message \"content\" is null or empty.");
                }
                this.c = uVarI.a(new id.j(a(kVarG.c(), str, map), new x()), new td.d());
            } catch (ClassCastException unused) {
                ed.t.f("Messaging", "Message", "Unable to create an in-app message, in-app message content is not of type String.", new Object[0]);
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
        a.put(((id.j) bVar.c.getInAppMessage()).getId(), bVar);
        return bVar;
    }

    Message d(String str) {
        if (td.m.a(str)) {
            return null;
        }
        return a.get(str);
    }

    private c0() {
    }
}

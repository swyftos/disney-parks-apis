package co.ujet.android.data.call;

import co.ujet.android.service.common.AgentManager;
import co.ujet.android.service.common.JoinedAgentRepository;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class InCallState {
    public final JoinedAgentRepository a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;

    public class Unmodifiable extends InCallState {
        public final InCallState g;

        public Unmodifiable(InCallState inCallState) {
            this.g = inCallState;
        }

        @Override // co.ujet.android.data.call.InCallState
        public final long a() {
            return this.g.a();
        }

        @Override // co.ujet.android.data.call.InCallState
        public final void a(long j) {
            throw null;
        }

        @Override // co.ujet.android.data.call.InCallState
        public final List b() {
            return this.g.b();
        }

        @Override // co.ujet.android.data.call.InCallState
        public final boolean c() {
            return this.g.e;
        }

        @Override // co.ujet.android.data.call.InCallState
        public final boolean d() {
            return InCallState.this.f;
        }

        @Override // co.ujet.android.data.call.InCallState
        public final boolean e() {
            return this.g.e();
        }

        @Override // co.ujet.android.data.call.InCallState
        public final boolean f() {
            return this.g.f();
        }

        @Override // co.ujet.android.data.call.InCallState
        public final boolean g() {
            return this.g.g();
        }

        @Override // co.ujet.android.data.call.InCallState
        public final void a(boolean z) {
            this.g.a(z);
        }
    }

    public InCallState() {
        this.a = null;
    }

    public long a() {
        return this.d;
    }

    public List b() {
        JoinedAgentRepository joinedAgentRepository = this.a;
        return joinedAgentRepository == null ? new ArrayList() : joinedAgentRepository.b();
    }

    public boolean c() {
        return this.e;
    }

    public boolean d() {
        return this.f;
    }

    public boolean e() {
        return this.b;
    }

    public boolean f() {
        return this.c;
    }

    public boolean g() {
        JoinedAgentRepository joinedAgentRepository = this.a;
        return joinedAgentRepository != null && joinedAgentRepository.a();
    }

    public final InCallState h() {
        return new Unmodifiable(this);
    }

    public InCallState(AgentManager agentManager) {
        this.a = agentManager;
        this.b = false;
        this.c = false;
        this.d = 0L;
        this.e = false;
    }

    public void a(long j) {
        if (this.d == 0) {
            this.d = j;
        }
    }

    public final void b(boolean z) {
        this.f = z;
    }

    public void a(boolean z) {
        this.e = z;
    }
}

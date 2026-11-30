package hk0;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s6 extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(o7 o7Var) {
        super(0);
        this.l = o7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        w3 w3Var = this.l.x;
        if (w3Var != null) {
            synchronized (w3Var) {
                for (int i = 0; i < w3Var.c.size(); i++) {
                    if (!w3Var.l.contains(Integer.valueOf(i))) {
                        try {
                            ((h9) ((u2) w3Var.c.get(i)).a).n();
                        } catch (IOException | RuntimeException e) {
                            w3Var.a.getClass();
                            m3.b(e.toString(), new Object[0]);
                        }
                        w3Var.l.add(Integer.valueOf(i));
                        m3 m3Var = w3Var.a;
                        Object[] objArr = {Integer.valueOf(i)};
                        m3Var.getClass();
                        m3.b("muxer %d released", objArr);
                    }
                }
                w3Var.c.clear();
                m3 m3Var2 = w3Var.a;
                String strName = w3Var.g.name();
                s5 s5Var = s5.RELEASED;
                m3Var2.getClass();
                m3.b("state changed from %s to %s", strName, s5Var);
                w3Var.g = s5Var;
            }
        }
        return Unit.INSTANCE;
    }
}

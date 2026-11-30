package jh;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class m {
    final Map<u, com.bumptech.glide.o> a = new HashMap();
    private final o.b b;

    class a implements l {
        final /* synthetic */ u a;

        a(u uVar) {
            this.a = uVar;
        }

        @Override // jh.l
        public void onDestroy() {
            m.this.a.remove(this.a);
        }

        @Override // jh.l
        public void onStart() {
        }

        @Override // jh.l
        public void onStop() {
        }
    }

    private final class b implements p {
        private final FragmentManager a;

        b(FragmentManager fragmentManager) {
            this.a = fragmentManager;
        }

        private void b(FragmentManager fragmentManager, Set<com.bumptech.glide.o> set) {
            List listE0 = fragmentManager.E0();
            int size = listE0.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = (Fragment) listE0.get(i);
                b(fragment.getChildFragmentManager(), set);
                com.bumptech.glide.o oVarA = m.this.a(fragment.getLifecycle());
                if (oVarA != null) {
                    set.add(oVarA);
                }
            }
        }

        @Override // jh.p
        public Set<com.bumptech.glide.o> a() {
            HashSet hashSet = new HashSet();
            b(this.a, hashSet);
            return hashSet;
        }
    }

    m(o.b bVar) {
        this.b = bVar;
    }

    com.bumptech.glide.o a(u uVar) {
        ph.l.a();
        return this.a.get(uVar);
    }

    com.bumptech.glide.o b(Context context, com.bumptech.glide.b bVar, u uVar, FragmentManager fragmentManager, boolean z) {
        ph.l.a();
        com.bumptech.glide.o oVarA = a(uVar);
        if (oVarA != null) {
            return oVarA;
        }
        k kVar = new k(uVar);
        com.bumptech.glide.o oVarA2 = this.b.a(bVar, kVar, new b(fragmentManager), context);
        this.a.put(uVar, oVarA2);
        kVar.a(new a(uVar));
        if (z) {
            oVarA2.onStart();
        }
        return oVarA2;
    }
}

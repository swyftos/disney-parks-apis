package ye0;

import android.view.View;
import androidx.core.view.a1;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import ze0.f;
import ze0.g;
import ze0.h;
import ze0.i;
import ze0.j;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class c extends ye0.b {

    protected static class a extends ze0.d {
        public a(ye0.a aVar) {
            super(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void q(ze0.a aVar, RecyclerView.f0 f0Var) {
            f0Var.itemView.setAlpha(1.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void r(ze0.a aVar, RecyclerView.f0 f0Var) {
            f0Var.itemView.setAlpha(1.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void s(ze0.a aVar, RecyclerView.f0 f0Var) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void t(ze0.a aVar) {
            a1 a1VarE = q0.e(aVar.a.itemView);
            a1VarE.b(1.0f);
            a1VarE.e(C());
            x(aVar, aVar.a, a1VarE);
        }

        @Override // ze0.d
        public boolean y(RecyclerView.f0 f0Var) {
            v(f0Var);
            f0Var.itemView.setAlpha(0.0f);
            n(new ze0.a(f0Var));
            return true;
        }
    }

    protected static class b extends f {
        public b(ye0.a aVar) {
            super(aVar);
        }

        @Override // ze0.f
        protected void E(ze0.c cVar) {
            a1 a1VarE = q0.e(cVar.a.itemView);
            a1VarE.l(0.0f);
            a1VarE.m(0.0f);
            a1VarE.e(C());
            a1VarE.b(1.0f);
            x(cVar, cVar.a, a1VarE);
        }

        @Override // ze0.f
        protected void F(ze0.c cVar) {
            a1 a1VarE = q0.e(cVar.b.itemView);
            a1VarE.e(C());
            a1VarE.l(cVar.e - cVar.c);
            a1VarE.m(cVar.f - cVar.d);
            a1VarE.b(0.0f);
            x(cVar, cVar.b, a1VarE);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void q(ze0.c cVar, RecyclerView.f0 f0Var) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public void r(ze0.c cVar, RecyclerView.f0 f0Var) {
            View view = f0Var.itemView;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public void s(ze0.c cVar, RecyclerView.f0 f0Var) {
            View view = f0Var.itemView;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }

        @Override // ze0.f
        public boolean y(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i, int i2, int i3, int i4) {
            float translationX = f0Var.itemView.getTranslationX();
            float translationY = f0Var.itemView.getTranslationY();
            float alpha = f0Var.itemView.getAlpha();
            v(f0Var);
            int i5 = (int) ((i3 - i) - translationX);
            int i6 = (int) ((i4 - i2) - translationY);
            f0Var.itemView.setTranslationX(translationX);
            f0Var.itemView.setTranslationY(translationY);
            f0Var.itemView.setAlpha(alpha);
            if (f0Var2 != null) {
                v(f0Var2);
                f0Var2.itemView.setTranslationX(-i5);
                f0Var2.itemView.setTranslationY(-i6);
                f0Var2.itemView.setAlpha(0.0f);
            }
            n(new ze0.c(f0Var, f0Var2, i, i2, i3, i4));
            return true;
        }
    }

    /* JADX INFO: renamed from: ye0.c$c, reason: collision with other inner class name */
    protected static class C0055c extends g {
        public C0055c(ye0.a aVar) {
            super(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void q(i iVar, RecyclerView.f0 f0Var) {
            View view = f0Var.itemView;
            int i = iVar.d - iVar.b;
            int i2 = iVar.e - iVar.c;
            if (i != 0) {
                q0.e(view).l(0.0f);
            }
            if (i2 != 0) {
                q0.e(view).m(0.0f);
            }
            if (i != 0) {
                view.setTranslationX(0.0f);
            }
            if (i2 != 0) {
                view.setTranslationY(0.0f);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void r(i iVar, RecyclerView.f0 f0Var) {
            View view = f0Var.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void s(i iVar, RecyclerView.f0 f0Var) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void t(i iVar) {
            View view = iVar.a.itemView;
            int i = iVar.d - iVar.b;
            int i2 = iVar.e - iVar.c;
            if (i != 0) {
                q0.e(view).l(0.0f);
            }
            if (i2 != 0) {
                q0.e(view).m(0.0f);
            }
            a1 a1VarE = q0.e(view);
            a1VarE.e(C());
            x(iVar, iVar.a, a1VarE);
        }

        @Override // ze0.g
        public boolean y(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4) {
            View view = f0Var.itemView;
            int translationX = (int) (i + view.getTranslationX());
            int translationY = (int) (i2 + f0Var.itemView.getTranslationY());
            v(f0Var);
            int i5 = i3 - translationX;
            int i6 = i4 - translationY;
            i iVar = new i(f0Var, translationX, translationY, i3, i4);
            if (i5 == 0 && i6 == 0) {
                e(iVar, iVar.a);
                iVar.a(iVar.a);
                return false;
            }
            if (i5 != 0) {
                view.setTranslationX(-i5);
            }
            if (i6 != 0) {
                view.setTranslationY(-i6);
            }
            n(iVar);
            return true;
        }
    }

    protected static class d extends h {
        public d(ye0.a aVar) {
            super(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void q(j jVar, RecyclerView.f0 f0Var) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void r(j jVar, RecyclerView.f0 f0Var) {
            f0Var.itemView.setAlpha(1.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void s(j jVar, RecyclerView.f0 f0Var) {
            f0Var.itemView.setAlpha(1.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ze0.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void t(j jVar) {
            a1 a1VarE = q0.e(jVar.a.itemView);
            a1VarE.e(C());
            a1VarE.b(0.0f);
            x(jVar, jVar.a, a1VarE);
        }

        @Override // ze0.h
        public boolean y(RecyclerView.f0 f0Var) {
            v(f0Var);
            n(new j(f0Var));
            return true;
        }
    }

    public boolean canReuseUpdatedViewHolder(RecyclerView.f0 f0Var, List<Object> list) {
        return !list.isEmpty() || super/*androidx.recyclerview.widget.RecyclerView.n*/.canReuseUpdatedViewHolder(f0Var, list);
    }

    @Override // ye0.b
    protected void m() {
        o();
    }

    @Override // ye0.b
    protected void n() {
        p(new a(this));
        s(new d(this));
        q(new b(this));
        r(new C0055c(this));
    }
}

package ee0;

import android.view.View;
import androidx.core.view.b1;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import fe0.f;
import fe0.g;
import fe0.h;
import fe0.i;
import fe0.j;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c extends ee0.b {

    protected static class a extends fe0.d {
        public a(ee0.a aVar) {
            super(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void q(fe0.a aVar, RecyclerView.g0 g0Var) {
            g0Var.itemView.setAlpha(1.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void r(fe0.a aVar, RecyclerView.g0 g0Var) {
            g0Var.itemView.setAlpha(1.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void s(fe0.a aVar, RecyclerView.g0 g0Var) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void t(fe0.a aVar) {
            b1 b1VarE = r0.e(aVar.a.itemView);
            b1VarE.b(1.0f);
            b1VarE.e(C());
            x(aVar, aVar.a, b1VarE);
        }

        @Override // fe0.d
        public boolean y(RecyclerView.g0 g0Var) {
            v(g0Var);
            g0Var.itemView.setAlpha(0.0f);
            n(new fe0.a(g0Var));
            return true;
        }
    }

    protected static class b extends f {
        public b(ee0.a aVar) {
            super(aVar);
        }

        @Override // fe0.f
        protected void E(fe0.c cVar) {
            b1 b1VarE = r0.e(cVar.a.itemView);
            b1VarE.l(0.0f);
            b1VarE.m(0.0f);
            b1VarE.e(C());
            b1VarE.b(1.0f);
            x(cVar, cVar.a, b1VarE);
        }

        @Override // fe0.f
        protected void F(fe0.c cVar) {
            b1 b1VarE = r0.e(cVar.b.itemView);
            b1VarE.e(C());
            b1VarE.l(cVar.e - cVar.c);
            b1VarE.m(cVar.f - cVar.d);
            b1VarE.b(0.0f);
            x(cVar, cVar.b, b1VarE);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void q(fe0.c cVar, RecyclerView.g0 g0Var) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public void r(fe0.c cVar, RecyclerView.g0 g0Var) {
            View view = g0Var.itemView;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public void s(fe0.c cVar, RecyclerView.g0 g0Var) {
            View view = g0Var.itemView;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }

        @Override // fe0.f
        public boolean y(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i, int i2, int i3, int i4) {
            float translationX = g0Var.itemView.getTranslationX();
            float translationY = g0Var.itemView.getTranslationY();
            float alpha = g0Var.itemView.getAlpha();
            v(g0Var);
            int i5 = (int) ((i3 - i) - translationX);
            int i6 = (int) ((i4 - i2) - translationY);
            g0Var.itemView.setTranslationX(translationX);
            g0Var.itemView.setTranslationY(translationY);
            g0Var.itemView.setAlpha(alpha);
            if (g0Var2 != null) {
                v(g0Var2);
                g0Var2.itemView.setTranslationX(-i5);
                g0Var2.itemView.setTranslationY(-i6);
                g0Var2.itemView.setAlpha(0.0f);
            }
            n(new fe0.c(g0Var, g0Var2, i, i2, i3, i4));
            return true;
        }
    }

    /* JADX INFO: renamed from: ee0.c$c, reason: collision with other inner class name */
    protected static class C0080c extends g {
        public C0080c(ee0.a aVar) {
            super(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void q(i iVar, RecyclerView.g0 g0Var) {
            View view = g0Var.itemView;
            int i = iVar.d - iVar.b;
            int i2 = iVar.e - iVar.c;
            if (i != 0) {
                r0.e(view).l(0.0f);
            }
            if (i2 != 0) {
                r0.e(view).m(0.0f);
            }
            if (i != 0) {
                view.setTranslationX(0.0f);
            }
            if (i2 != 0) {
                view.setTranslationY(0.0f);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void r(i iVar, RecyclerView.g0 g0Var) {
            View view = g0Var.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void s(i iVar, RecyclerView.g0 g0Var) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void t(i iVar) {
            View view = iVar.a.itemView;
            int i = iVar.d - iVar.b;
            int i2 = iVar.e - iVar.c;
            if (i != 0) {
                r0.e(view).l(0.0f);
            }
            if (i2 != 0) {
                r0.e(view).m(0.0f);
            }
            b1 b1VarE = r0.e(view);
            b1VarE.e(C());
            x(iVar, iVar.a, b1VarE);
        }

        @Override // fe0.g
        public boolean y(RecyclerView.g0 g0Var, int i, int i2, int i3, int i4) {
            View view = g0Var.itemView;
            int translationX = (int) (i + view.getTranslationX());
            int translationY = (int) (i2 + g0Var.itemView.getTranslationY());
            v(g0Var);
            int i5 = i3 - translationX;
            int i6 = i4 - translationY;
            i iVar = new i(g0Var, translationX, translationY, i3, i4);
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
        public d(ee0.a aVar) {
            super(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void q(j jVar, RecyclerView.g0 g0Var) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void r(j jVar, RecyclerView.g0 g0Var) {
            g0Var.itemView.setAlpha(1.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void s(j jVar, RecyclerView.g0 g0Var) {
            g0Var.itemView.setAlpha(1.0f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fe0.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void t(j jVar) {
            b1 b1VarE = r0.e(jVar.a.itemView);
            b1VarE.e(C());
            b1VarE.b(0.0f);
            x(jVar, jVar.a, b1VarE);
        }

        @Override // fe0.h
        public boolean y(RecyclerView.g0 g0Var) {
            v(g0Var);
            n(new j(g0Var));
            return true;
        }
    }

    public boolean canReuseUpdatedViewHolder(RecyclerView.g0 g0Var, List<Object> list) {
        return !list.isEmpty() || super/*androidx.recyclerview.widget.RecyclerView.n*/.canReuseUpdatedViewHolder(g0Var, list);
    }

    @Override // ee0.b
    protected void m() {
        o();
    }

    @Override // ee0.b
    protected void n() {
        p(new a(this));
        s(new d(this));
        q(new b(this));
        r(new C0080c(this));
    }
}

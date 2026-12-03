package Ua;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Ua.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R4\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LUa/e;", "LTa/j;", "LPa/e;", "", "input", "", "startIndex", "limit", "Lkotlin/Function2;", "Lza/q;", "getNextMatch", "<init>", "(Ljava/lang/CharSequence;IILKa/p;)V", "", "iterator", "()Ljava/util/Iterator;", "a", "Ljava/lang/CharSequence;", "b", "I", "c", "d", "LKa/p;", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class C0463e implements Ta.j<Pa.e> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CharSequence input;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int startIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int limit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Ka.p<CharSequence, Integer, p079za.q<Integer, Integer>> getNextMatch;

    /* JADX INFO: renamed from: Ua.e$a */
    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0014\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\f\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u0010¨\u0006#"}, d2 = {"Ua/e$a", "", "LPa/e;", "Lza/G;", "a", "()V", "b", "()LPa/e;", "", "hasNext", "()Z", "", "I", "getNextState", "()I", "setNextState", "(I)V", "nextState", "getCurrentStartIndex", "setCurrentStartIndex", "currentStartIndex", "c", "getNextSearchIndex", "setNextSearchIndex", "nextSearchIndex", "d", "LPa/e;", "getNextItem", "setNextItem", "(LPa/e;)V", "nextItem", "e", "getCounter", "setCounter", "counter", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements Iterator<Pa.e>, La.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private int nextState = -1;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int currentStartIndex;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int nextSearchIndex;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Pa.e nextItem;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int counter;

        a() {
            int iG = Pa.f.g(C0463e.this.startIndex, 0, C0463e.this.input.length());
            this.currentStartIndex = iG;
            this.nextSearchIndex = iG;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:12:0x0030 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0097  */
        private final void a() {
            p079za.q qVar;
            if (this.nextSearchIndex < 0) {
                this.nextState = 0;
                this.nextItem = null;
                return;
            }
            if (C0463e.this.limit > 0) {
                int i = this.counter + 1;
                this.counter = i;
                if (i >= C0463e.this.limit) {
                    this.nextItem = new Pa.e(this.currentStartIndex, G.a0(C0463e.this.input));
                    this.nextSearchIndex = -1;
                } else if (this.nextSearchIndex > C0463e.this.input.length() && (qVar = (p079za.q) C0463e.this.getNextMatch.invoke(C0463e.this.input, Integer.valueOf(this.nextSearchIndex))) != null) {
                    int iIntValue = ((Number) qVar.a()).intValue();
                    int iIntValue2 = ((Number) qVar.b()).intValue();
                    this.nextItem = Pa.f.k(this.currentStartIndex, iIntValue);
                    int i2 = iIntValue + iIntValue2;
                    this.currentStartIndex = i2;
                    this.nextSearchIndex = i2 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.nextItem = new Pa.e(this.currentStartIndex, G.a0(C0463e.this.input));
                    this.nextSearchIndex = -1;
                }
            } else if (this.nextSearchIndex > C0463e.this.input.length()) {
                this.nextItem = new Pa.e(this.currentStartIndex, G.a0(C0463e.this.input));
                this.nextSearchIndex = -1;
            } else {
                int iIntValue3 = ((Number) qVar.a()).intValue();
                int iIntValue4 = ((Number) qVar.b()).intValue();
                this.nextItem = Pa.f.k(this.currentStartIndex, iIntValue3);
                int i3 = iIntValue3 + iIntValue4;
                this.currentStartIndex = i3;
                this.nextSearchIndex = i3 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.nextState = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Pa.e next() {
            if (this.nextState == -1) {
                a();
            }
            if (this.nextState == 0) {
                throw new NoSuchElementException();
            }
            Pa.e eVar = this.nextItem;
            C1346t.d(eVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.nextItem = null;
            this.nextState = -1;
            return eVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextState == -1) {
                a();
            }
            return this.nextState == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0463e(CharSequence input, int i, int i2, Ka.p<? super CharSequence, ? super Integer, p079za.q<Integer, Integer>> getNextMatch) {
        C1346t.f(input, "input");
        C1346t.f(getNextMatch, "getNextMatch");
        this.input = input;
        this.startIndex = i;
        this.limit = i2;
        this.getNextMatch = getNextMatch;
    }

    @Override // Ta.j
    public Iterator<Pa.e> iterator() {
        return new a();
    }
}

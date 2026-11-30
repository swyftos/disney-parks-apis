package wj0;

import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.w;
import n1.w3;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatField", "", "readOnly", "displayValidationErrors", "", "b", "(Landroidx/compose/ui/e;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;ZZLn1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0094  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void b(@Nullable androidx.compose.ui.e eVar, @NotNull final PreChatField preChatField, boolean z, boolean z2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        final androidx.compose.ui.e eVar2;
        final boolean z6;
        final boolean z7;
        w3 w3VarC;
        boolean z8;
        boolean z9;
        Intrinsics.checkNotNullParameter(preChatField, "preChatField");
        n1.m mVarA = mVar.A(-479528992);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(preChatField) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                z3 = z;
                i3 |= mVarA.t(z3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (mVarA.t(z4)) {
                        i5 = NewHope.SENDB_BYTES;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i3 & 1)) {
                    if (i6 != 0) {
                        eVar = androidx.compose.ui.e.a;
                    }
                    if (i7 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (w.P()) {
                        w.Y(-479528992, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatCheckboxField (PreChatCheckboxField.kt:17)");
                    }
                    int i8 = i3 >> 3;
                    int i9 = ((i3 << 3) & 112) | (i8 & 14) | (i8 & 896);
                    eVar2 = eVar;
                    vj0.e.e(preChatField, eVar2, z9, (z8 && preChatField.isEditable()) ? false : true, preChatField.isEditable(), mVarA, i9, 0);
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z9;
                    z6 = z8;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z6 = z3;
                    z7 = z4;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: wj0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return b.c(eVar2, preChatField, z6, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i3 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i3 & 1)) {
                if (i6 != 0) {
                    eVar = androidx.compose.ui.e.a;
                }
                if (i7 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (w.P()) {
                    w.Y(-479528992, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatCheckboxField (PreChatCheckboxField.kt:17)");
                }
                int i10 = i3 >> 3;
                int i11 = ((i3 << 3) & 112) | (i10 & 14) | (i10 & 896);
                eVar2 = eVar;
                vj0.e.e(preChatField, eVar2, z9, (z8 && preChatField.isEditable()) ? false : true, preChatField.isEditable(), mVarA, i11, 0);
                if (w.P()) {
                    w.X();
                }
                z7 = z9;
                z6 = z8;
            } else {
                mVarA.n();
                eVar2 = eVar;
                z6 = z3;
                z7 = z4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: wj0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return b.c(eVar2, preChatField, z6, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        z3 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (mVarA.t(z4)) {
                    i5 = NewHope.SENDB_BYTES;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i3 & 1)) {
                if (i6 != 0) {
                    eVar = androidx.compose.ui.e.a;
                }
                if (i7 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (w.P()) {
                    w.Y(-479528992, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatCheckboxField (PreChatCheckboxField.kt:17)");
                }
                int i12 = i3 >> 3;
                int i13 = ((i3 << 3) & 112) | (i12 & 14) | (i12 & 896);
                eVar2 = eVar;
                vj0.e.e(preChatField, eVar2, z9, (z8 && preChatField.isEditable()) ? false : true, preChatField.isEditable(), mVarA, i13, 0);
                if (w.P()) {
                    w.X();
                }
                z7 = z9;
                z6 = z8;
            } else {
                mVarA.n();
                eVar2 = eVar;
                z6 = z3;
                z7 = z4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: wj0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return b.c(eVar2, preChatField, z6, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
        if ((i3 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i3 & 1)) {
            if (i6 != 0) {
                eVar = androidx.compose.ui.e.a;
            }
            if (i7 != 0) {
                z8 = false;
            } else {
                z8 = z3;
            }
            if (i4 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (w.P()) {
                w.Y(-479528992, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatCheckboxField (PreChatCheckboxField.kt:17)");
            }
            int i14 = i3 >> 3;
            int i15 = ((i3 << 3) & 112) | (i14 & 14) | (i14 & 896);
            eVar2 = eVar;
            vj0.e.e(preChatField, eVar2, z9, (z8 && preChatField.isEditable()) ? false : true, preChatField.isEditable(), mVarA, i15, 0);
            if (w.P()) {
                w.X();
            }
            z7 = z9;
            z6 = z8;
        } else {
            mVarA.n();
            eVar2 = eVar;
            z6 = z3;
            z7 = z4;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: wj0.a
                public final Object invoke(Object obj, Object obj2) {
                    return b.c(eVar2, preChatField, z6, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.e eVar, PreChatField preChatField, boolean z, boolean z2, int i, int i2, n1.m mVar, int i3) {
        b(eVar, preChatField, z, z2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}

package mk0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.twobigears.audio360.AudioEngine;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatField", "", "readOnly", "displayValidationErrors", "", "b", "(Landroidx/compose/ui/Modifier;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;ZZLandroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void b(Modifier modifier, final PreChatField preChatField, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        final Modifier modifier2;
        final boolean z6;
        final boolean z7;
        d3 d3VarF;
        boolean z8;
        boolean z9;
        Intrinsics.checkNotNullParameter(preChatField, "preChatField");
        Composer composerD = composer.D(-479528992);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(preChatField) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                z3 = z;
                i3 |= composerD.w(z3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (composerD.w(z4)) {
                        i5 = 2048;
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
                if (composerD.g(z5, i3 & 1)) {
                    if (i6 != 0) {
                        modifier = Modifier.a;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-479528992, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatCheckboxField (PreChatCheckboxField.kt:17)");
                    }
                    int i8 = i3 >> 3;
                    int i9 = ((i3 << 3) & 112) | (i8 & 14) | (i8 & 896);
                    modifier2 = modifier;
                    lk0.e.e(preChatField, modifier2, z9, (z8 && preChatField.isEditable()) ? false : true, preChatField.isEditable(), composerD, i9, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z7 = z9;
                    z6 = z8;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    z6 = z3;
                    z7 = z4;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: mk0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return b.c(modifier2, preChatField, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            if (composerD.g(z5, i3 & 1)) {
                if (i6 != 0) {
                    modifier = Modifier.a;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-479528992, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatCheckboxField (PreChatCheckboxField.kt:17)");
                }
                int i10 = i3 >> 3;
                int i11 = ((i3 << 3) & 112) | (i10 & 14) | (i10 & 896);
                modifier2 = modifier;
                lk0.e.e(preChatField, modifier2, z9, (z8 && preChatField.isEditable()) ? false : true, preChatField.isEditable(), composerD, i11, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z7 = z9;
                z6 = z8;
            } else {
                composerD.r();
                modifier2 = modifier;
                z6 = z3;
                z7 = z4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: mk0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return b.c(modifier2, preChatField, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z3 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (composerD.w(z4)) {
                    i5 = 2048;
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
            if (composerD.g(z5, i3 & 1)) {
                if (i6 != 0) {
                    modifier = Modifier.a;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-479528992, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatCheckboxField (PreChatCheckboxField.kt:17)");
                }
                int i12 = i3 >> 3;
                int i13 = ((i3 << 3) & 112) | (i12 & 14) | (i12 & 896);
                modifier2 = modifier;
                lk0.e.e(preChatField, modifier2, z9, (z8 && preChatField.isEditable()) ? false : true, preChatField.isEditable(), composerD, i13, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z7 = z9;
                z6 = z8;
            } else {
                composerD.r();
                modifier2 = modifier;
                z6 = z3;
                z7 = z4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: mk0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return b.c(modifier2, preChatField, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
        if (composerD.g(z5, i3 & 1)) {
            if (i6 != 0) {
                modifier = Modifier.a;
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
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-479528992, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatCheckboxField (PreChatCheckboxField.kt:17)");
            }
            int i14 = i3 >> 3;
            int i15 = ((i3 << 3) & 112) | (i14 & 14) | (i14 & 896);
            modifier2 = modifier;
            lk0.e.e(preChatField, modifier2, z9, (z8 && preChatField.isEditable()) ? false : true, preChatField.isEditable(), composerD, i15, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z7 = z9;
            z6 = z8;
        } else {
            composerD.r();
            modifier2 = modifier;
            z6 = z3;
            z7 = z4;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk0.a
                public final Object invoke(Object obj, Object obj2) {
                    return b.c(modifier2, preChatField, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Modifier modifier, PreChatField preChatField, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        b(modifier, preChatField, z, z2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}

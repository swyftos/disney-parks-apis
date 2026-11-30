package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m3 extends ec2 implements fv3 {
    public final /* synthetic */ List b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(List list, boolean z) {
        super(2);
        this.b = list;
        this.c = z;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00e3 A[EDGE_INSN: B:59:0x00e3->B:60:0x00e4 BREAK  A[LOOP:0: B:28:0x006c->B:40:0x00a1]] */
    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        Object next;
        y56 y56Var;
        String str;
        boolean z;
        Object next2;
        CharSequence charSequence = (CharSequence) obj;
        int iIntValue = ((Number) obj2).intValue();
        vc0.j(charSequence, "$this$$receiver");
        List list = this.b;
        boolean z2 = this.c;
        if (z2 || list.size() != 1) {
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            ev2 ev2Var = new ev2(iIntValue, charSequence.length());
            if (!(charSequence instanceof String)) {
                int i = ev2Var.b;
                int i2 = ev2Var.c;
                if ((i2 > 0 && iIntValue <= i) || (i2 < 0 && i <= iIntValue)) {
                    int i3 = iIntValue;
                    while (true) {
                        Iterator it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            str = (String) next;
                        } while (!rn.o(str, 0, charSequence, i3, str.length(), z2));
                        String str2 = (String) next;
                        if (str2 == null) {
                            if (i3 == i) {
                                y56Var = null;
                                break;
                            }
                            i3 += i2;
                        } else {
                            y56Var = new y56(Integer.valueOf(i3), str2);
                            break;
                        }
                    }
                } else {
                    y56Var = null;
                    break;
                }
            } else {
                int i4 = ev2Var.b;
                int i5 = ev2Var.c;
                if ((i5 > 0 && iIntValue <= i4) || (i5 < 0 && i4 <= iIntValue)) {
                    int i6 = iIntValue;
                    while (true) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = z2;
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                            String str3 = (String) next2;
                            z = z2;
                            if (rn.p(str3, 0, (String) charSequence, i6, str3.length(), z)) {
                                break;
                            }
                            z2 = z;
                        }
                        String str4 = (String) next2;
                        if (str4 == null) {
                            if (i6 == i4) {
                                y56Var = null;
                                break;
                            }
                            i6 += i5;
                            z2 = z;
                        } else {
                            y56Var = new y56(Integer.valueOf(i6), str4);
                            break;
                        }
                    }
                } else {
                    y56Var = null;
                    break;
                }
            }
        } else {
            int size = list.size();
            if (size == 0) {
                throw new NoSuchElementException("List is empty.");
            }
            if (size != 1) {
                throw new IllegalArgumentException("List has more than one element.");
            }
            String str5 = (String) list.get(0);
            int iD = rn.d(charSequence, str5, iIntValue, false, 4);
            if (iD < 0) {
                y56Var = null;
                break;
            }
            y56Var = new y56(Integer.valueOf(iD), str5);
        }
        if (y56Var != null) {
            return new y56(y56Var.a, Integer.valueOf(((String) y56Var.b).length()));
        }
        return null;
    }
}

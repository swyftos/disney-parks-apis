package com.disney.wdpro.fnb.commons.compose.ui.components.tabs;

import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.u;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.h9;
import c1.oa;
import c1.z3;
import c1.z8;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import g3.d0;
import g3.g0;
import j3.g3;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n1.z0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a¡\u0001\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/j;", "options", "", "indexTabSelected", "Lkotlin/Function1;", "", "onTabOptionClicked", "Landroidx/compose/ui/graphics/x1;", "selectedTabShape", "Landroidx/compose/ui/graphics/i0;", "selectedTabTextColor", "selectedTabColor", "tabShape", "tabTextColor", "Landroidx/compose/foundation/t;", "tabBorder", "tabColor", "firstTabShape", "lastTabShape", "g", "(Landroidx/compose/ui/e;Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/x1;JJLandroidx/compose/ui/graphics/x1;JLandroidx/compose/foundation/t;JLandroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/x1;Ln1/m;III)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomTabs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomTabs.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/tabs/CustomTabsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1282#2,6:116\n1282#2,6:127\n1282#2,6:133\n1282#2,6:142\n1282#2,6:148\n113#3:122\n113#3:123\n113#3:124\n113#3:125\n113#3:126\n113#3:139\n1878#4,2:140\n1880#4:154\n*S KotlinDebug\n*F\n+ 1 CustomTabs.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/tabs/CustomTabsKt\n*L\n35#1:116,6\n46#1:127,6\n47#1:133,6\n62#1:142,6\n93#1:148,6\n36#1:122\n39#1:123\n41#1:124\n43#1:125\n44#1:126\n54#1:139\n60#1:140,2\n60#1:154\n*E\n"})
public final class i {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.fnb.commons.compose.ui.components.tabs.CustomTabsKt$CustomTabs$2$1", f = "CustomTabs.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $indexTabSelected;
        final /* synthetic */ b2<Integer> $selectedIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b2<Integer> b2Var, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$selectedIndex = b2Var;
            this.$indexTabSelected = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$selectedIndex, this.$indexTabSelected, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$selectedIndex.setValue(Boxing.boxInt(this.$indexTabSelected));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0121 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x0127  */
    /* JADX WARN: Code duplicated, block: B:108:0x012d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0131  */
    /* JADX WARN: Code duplicated, block: B:113:0x013c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x0143  */
    /* JADX WARN: Code duplicated, block: B:119:0x014b  */
    /* JADX WARN: Code duplicated, block: B:121:0x014f  */
    /* JADX WARN: Code duplicated, block: B:124:0x015a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0161  */
    /* JADX WARN: Code duplicated, block: B:130:0x0167  */
    /* JADX WARN: Code duplicated, block: B:132:0x016b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0176 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x017f  */
    /* JADX WARN: Code duplicated, block: B:142:0x018e  */
    /* JADX WARN: Code duplicated, block: B:146:0x0198  */
    /* JADX WARN: Code duplicated, block: B:149:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:182:0x0208 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x020a  */
    /* JADX WARN: Code duplicated, block: B:184:0x020d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0211  */
    /* JADX WARN: Code duplicated, block: B:188:0x0215  */
    /* JADX WARN: Code duplicated, block: B:190:0x0221  */
    /* JADX WARN: Code duplicated, block: B:194:0x0232  */
    /* JADX WARN: Code duplicated, block: B:197:0x0241  */
    /* JADX WARN: Code duplicated, block: B:200:0x0255  */
    /* JADX WARN: Code duplicated, block: B:203:0x0269  */
    /* JADX WARN: Code duplicated, block: B:204:0x0277  */
    /* JADX WARN: Code duplicated, block: B:207:0x027d  */
    /* JADX WARN: Code duplicated, block: B:208:0x028e  */
    /* JADX WARN: Code duplicated, block: B:211:0x0294  */
    /* JADX WARN: Code duplicated, block: B:212:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:215:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:216:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:219:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:220:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:223:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:224:0x0305  */
    /* JADX WARN: Code duplicated, block: B:227:0x031e  */
    /* JADX WARN: Code duplicated, block: B:228:0x0329  */
    /* JADX WARN: Code duplicated, block: B:231:0x0338  */
    /* JADX WARN: Code duplicated, block: B:234:0x034e  */
    /* JADX WARN: Code duplicated, block: B:237:0x0356  */
    /* JADX WARN: Code duplicated, block: B:239:0x035c  */
    /* JADX WARN: Code duplicated, block: B:242:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:244:0x0408  */
    /* JADX WARN: Code duplicated, block: B:247:0x0426  */
    /* JADX WARN: Code duplicated, block: B:249:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x010a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    public static final void g(@Nullable androidx.compose.ui.e eVar, @NotNull final List<TabModel> list, int i, @Nullable Function1<? super TabModel, Unit> function1, @Nullable x1 x1Var, long j, long j2, @Nullable x1 x1Var2, long j3, @Nullable t tVar, long j4, @Nullable x1 x1Var3, @Nullable x1 x1Var4, @Nullable m mVar, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        final Function1<? super TabModel, Unit> function2;
        int i8;
        x1 x1VarD;
        long jK;
        final long j5;
        int i9;
        int i10;
        boolean z;
        final androidx.compose.ui.e eVar2;
        final x1 x1Var5;
        final x1 x1Var6;
        final x1 x1Var7;
        m mVar2;
        final int i11;
        final Function1<? super TabModel, Unit> function3;
        final x1 x1Var8;
        final long j6;
        final long j7;
        final t tVar2;
        final long j8;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        x1 x1VarD2;
        long jI;
        t tVarA;
        long jN;
        int i12;
        x1 x1VarD3;
        x1 x1Var9;
        int i13;
        long j9;
        int i14;
        x1 x1VarD4;
        final t tVar3;
        final x1 x1Var10;
        int i15;
        androidx.compose.ui.e eVar4;
        final long j10;
        Object objN;
        Object objN2;
        m.a aVar;
        final b2 b2Var;
        boolean z2;
        Object objN3;
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(list, "options");
        m mVarA = mVar.A(-781827578);
        int i18 = i4 & 1;
        if (i18 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = (mVarA.changed(eVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= mVarA.P(list) ? 32 : 16;
        }
        int i19 = i4 & 4;
        if (i19 == 0) {
            if ((i2 & 384) == 0) {
                i6 = i;
                i5 |= mVarA.w(i6) ? 256 : 128;
            }
            i7 = i4 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    function2 = function1;
                    if (mVarA.P(function2)) {
                        i8 = 2048;
                    } else {
                        i8 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i5 |= i8;
                }
                if ((i2 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        x1VarD = x1Var;
                        int i20 = mVarA.changed(x1VarD) ? 16384 : 8192;
                        i5 |= i20;
                    } else {
                        x1VarD = x1Var;
                    }
                    i5 |= i20;
                } else {
                    x1VarD = x1Var;
                }
                if ((i2 & 196608) == 0) {
                    jK = j;
                    if ((i4 & 32) == 0 || !mVarA.x(jK)) {
                        i17 = Streams.DEFAULT_BUFFER_SIZE;
                    } else {
                        i17 = 131072;
                    }
                    i5 |= i17;
                } else {
                    jK = j;
                }
                if ((i2 & 1572864) == 0) {
                    j5 = j2;
                    if ((i4 & 64) == 0 || !mVarA.x(j5)) {
                        i16 = 524288;
                    } else {
                        i16 = 1048576;
                    }
                    i5 |= i16;
                } else {
                    j5 = j2;
                }
                if ((i2 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !mVarA.changed(x1Var2)) ? 4194304 : 8388608;
                }
                if ((i2 & 100663296) != 0) {
                    i5 |= ((i4 & 256) == 0 || !mVarA.x(j3)) ? 33554432 : 67108864;
                }
                if ((i2 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(tVar)) ? 268435456 : 536870912;
                }
                if ((i3 & 6) == 0) {
                    i9 = i3 | (((i4 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.x(j4)) ? 2 : 4);
                } else {
                    i9 = i3;
                }
                if ((i3 & 48) != 0) {
                    i9 |= ((i4 & 2048) == 0 || !mVarA.changed(x1Var3)) ? 16 : 32;
                }
                if ((i3 & 384) != 0) {
                    i9 |= ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) == 0 || !mVarA.changed(x1Var4)) ? 128 : 256;
                }
                i10 = i9;
                if ((i5 & 306783379) == 306783378 || (i10 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i2 & 1) != 0 || mVarA.p()) {
                        if (i18 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i19 != 0) {
                            i6 = 0;
                        }
                        if (i7 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.c
                                    public final Object invoke(Object obj) {
                                        return i.h((TabModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            x1VarD = o0.h.d(x3.h.h(25));
                        }
                        if ((i4 & 32) != 0) {
                            jK = z3.a.a(mVarA, z3.b).k();
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            j5 = z3.a.a(mVarA, z3.b).j();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            x1VarD2 = o0.h.d(x3.h.h(25));
                            i5 &= -29360129;
                        } else {
                            x1VarD2 = x1Var2;
                        }
                        if ((i4 & 256) != 0) {
                            jI = z3.a.a(mVarA, z3.b).i();
                            i5 &= -234881025;
                        } else {
                            jI = j3;
                        }
                        if ((i4 & 512) != 0) {
                            tVarA = u.a(x3.h.h(2), z3.a.a(mVarA, z3.b).j());
                            i5 = (-1879048193) & i5;
                        } else {
                            tVarA = tVar;
                        }
                        if ((i4 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                            jN = z3.a.a(mVarA, z3.b).n();
                            i10 &= -15;
                        } else {
                            jN = j4;
                        }
                        if ((i4 & 2048) != 0) {
                            i12 = 25;
                            x1VarD3 = o0.h.d(x3.h.h(25));
                            i10 &= -113;
                        } else {
                            i12 = 25;
                            x1VarD3 = x1Var3;
                        }
                        if ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                            x1Var9 = x1VarD3;
                            i14 = i5;
                            j10 = jN;
                            x1VarD4 = o0.h.d(x3.h.h(i12));
                            i13 = i6;
                            long j11 = j5;
                            tVar3 = tVarA;
                            x1Var10 = x1VarD2;
                            i15 = i10 & (-897);
                            j9 = j11;
                            eVar4 = eVar3;
                        } else {
                            x1Var9 = x1VarD3;
                            i13 = i6;
                            j9 = j5;
                            i14 = i5;
                            x1VarD4 = x1Var4;
                            tVar3 = tVarA;
                            x1Var10 = x1VarD2;
                            i15 = i10;
                            eVar4 = eVar3;
                            j10 = jN;
                        }
                    } else {
                        mVarA.n();
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                        }
                        if ((i4 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                            i10 &= -15;
                        }
                        if ((i4 & 2048) != 0) {
                            i10 &= -113;
                        }
                        if ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                            i10 &= -897;
                        }
                        jI = j3;
                        x1VarD4 = x1Var4;
                        i15 = i10;
                        i13 = i6;
                        j9 = j5;
                        i14 = i5;
                        eVar4 = eVar;
                        x1Var10 = x1Var2;
                        tVar3 = tVar;
                        j10 = j4;
                        x1Var9 = x1Var3;
                    }
                    mVarA.H();
                    final x1 x1Var11 = x1VarD4;
                    if (w.P()) {
                        w.Y(-781827578, i14, i15, "com.disney.wdpro.fnb.commons.compose.ui.components.tabs.CustomTabs (CustomTabs.kt:44)");
                    }
                    objN2 = mVarA.N();
                    aVar = m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = j4.i(Integer.valueOf(i13), (i4) null, 2, (Object) null);
                        mVarA.G(objN2);
                    }
                    b2Var = (b2) objN2;
                    Unit unit = Unit.INSTANCE;
                    z2 = (i14 & 896) == 256;
                    objN3 = mVarA.N();
                    if (z2 || objN3 == aVar.a()) {
                        objN3 = new a(b2Var, i13, null);
                        mVarA.G(objN3);
                    }
                    z0.g(unit, (Function2) objN3, mVarA, 6);
                    float f = 8;
                    androidx.compose.ui.e eVar5 = eVar4;
                    final x1 x1Var12 = x1Var9;
                    final long j12 = j9;
                    x1Var8 = x1VarD;
                    final long j13 = jK;
                    int i21 = i13;
                    final long j14 = jI;
                    h9.b(((Number) b2Var.getValue()).intValue(), f2.e.a(p2.o(eVar4, x3.h.h(f), x3.h.h(f)), o0.h.a(50)), i0.b.k(), 0L, b.INSTANCE.b(), (Function2) null, v.e(-539146850, true, new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.d
                        public final Object invoke(Object obj, Object obj2) {
                            return i.i(list, b2Var, x1Var12, x1Var11, x1Var8, j12, x1Var10, tVar3, j10, function2, j13, j14, (m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, 1597824, 40);
                    if (w.P()) {
                        w.X();
                    }
                    x1Var7 = x1Var11;
                    mVar2 = mVarA;
                    function3 = function2;
                    i11 = i21;
                    eVar2 = eVar5;
                    x1Var6 = x1Var9;
                    long j15 = j10;
                    x1Var5 = x1Var10;
                    j7 = j14;
                    tVar2 = tVar3;
                    j5 = j12;
                    j8 = j15;
                    j6 = j13;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    x1Var5 = x1Var2;
                    x1Var6 = x1Var3;
                    x1Var7 = x1Var4;
                    mVar2 = mVarA;
                    i11 = i6;
                    function3 = function2;
                    x1Var8 = x1VarD;
                    j6 = jK;
                    j7 = j3;
                    tVar2 = tVar;
                    j8 = j4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.e
                        public final Object invoke(Object obj, Object obj2) {
                            return i.m(eVar2, list, i11, function3, x1Var8, j6, j5, x1Var5, j7, tVar2, j8, x1Var6, x1Var7, i2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            function2 = function1;
            if ((i2 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    x1VarD = x1Var;
                    if (mVarA.changed(x1VarD)) {
                    }
                    i5 |= i20;
                } else {
                    x1VarD = x1Var;
                }
                i5 |= i20;
            } else {
                x1VarD = x1Var;
            }
            if ((i2 & 196608) == 0) {
                jK = j;
                if ((i4 & 32) == 0) {
                    i17 = Streams.DEFAULT_BUFFER_SIZE;
                } else {
                    i17 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i17;
            } else {
                jK = j;
            }
            if ((i2 & 1572864) == 0) {
                j5 = j2;
                if ((i4 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i5 |= i16;
            } else {
                j5 = j2;
            }
            if ((i2 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !mVarA.changed(x1Var2)) ? 4194304 : 8388608;
            }
            if ((i2 & 100663296) != 0) {
                i5 |= ((i4 & 256) == 0 || !mVarA.x(j3)) ? 33554432 : 67108864;
            }
            if ((i2 & 805306368) != 0) {
                i5 |= ((i4 & 512) == 0 || !mVarA.changed(tVar)) ? 268435456 : 536870912;
            }
            if ((i3 & 6) == 0) {
                i9 = i3 | (((i4 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.x(j4)) ? 2 : 4);
            } else {
                i9 = i3;
            }
            if ((i3 & 48) != 0) {
                i9 |= ((i4 & 2048) == 0 || !mVarA.changed(x1Var3)) ? 16 : 32;
            }
            if ((i3 & 384) != 0) {
                i9 |= ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) == 0 || !mVarA.changed(x1Var4)) ? 128 : 256;
            }
            i10 = i9;
            if ((i5 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (mVarA.e(z, i5 & 1)) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if (i18 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i19 != 0) {
                        i6 = 0;
                    }
                    if (i7 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.c
                                public final Object invoke(Object obj) {
                                    return i.h((TabModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        x1VarD = o0.h.d(x3.h.h(25));
                    }
                    if ((i4 & 32) != 0) {
                        jK = z3.a.a(mVarA, z3.b).k();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        j5 = z3.a.a(mVarA, z3.b).j();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        x1VarD2 = o0.h.d(x3.h.h(25));
                        i5 &= -29360129;
                    } else {
                        x1VarD2 = x1Var2;
                    }
                    if ((i4 & 256) != 0) {
                        jI = z3.a.a(mVarA, z3.b).i();
                        i5 &= -234881025;
                    } else {
                        jI = j3;
                    }
                    if ((i4 & 512) != 0) {
                        tVarA = u.a(x3.h.h(2), z3.a.a(mVarA, z3.b).j());
                        i5 = (-1879048193) & i5;
                    } else {
                        tVarA = tVar;
                    }
                    if ((i4 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                        jN = z3.a.a(mVarA, z3.b).n();
                        i10 &= -15;
                    } else {
                        jN = j4;
                    }
                    if ((i4 & 2048) != 0) {
                        i12 = 25;
                        x1VarD3 = o0.h.d(x3.h.h(25));
                        i10 &= -113;
                    } else {
                        i12 = 25;
                        x1VarD3 = x1Var3;
                    }
                    if ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                        x1Var9 = x1VarD3;
                        i14 = i5;
                        j10 = jN;
                        x1VarD4 = o0.h.d(x3.h.h(i12));
                        i13 = i6;
                        long j16 = j5;
                        tVar3 = tVarA;
                        x1Var10 = x1VarD2;
                        i15 = i10 & (-897);
                        j9 = j16;
                        eVar4 = eVar3;
                    } else {
                        x1Var9 = x1VarD3;
                        i13 = i6;
                        j9 = j5;
                        i14 = i5;
                        x1VarD4 = x1Var4;
                        tVar3 = tVarA;
                        x1Var10 = x1VarD2;
                        i15 = i10;
                        eVar4 = eVar3;
                        j10 = jN;
                    }
                } else {
                    if (i18 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i19 != 0) {
                        i6 = 0;
                    }
                    if (i7 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.c
                                public final Object invoke(Object obj) {
                                    return i.h((TabModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        x1VarD = o0.h.d(x3.h.h(25));
                    }
                    if ((i4 & 32) != 0) {
                        jK = z3.a.a(mVarA, z3.b).k();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        j5 = z3.a.a(mVarA, z3.b).j();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        x1VarD2 = o0.h.d(x3.h.h(25));
                        i5 &= -29360129;
                    } else {
                        x1VarD2 = x1Var2;
                    }
                    if ((i4 & 256) != 0) {
                        jI = z3.a.a(mVarA, z3.b).i();
                        i5 &= -234881025;
                    } else {
                        jI = j3;
                    }
                    if ((i4 & 512) != 0) {
                        tVarA = u.a(x3.h.h(2), z3.a.a(mVarA, z3.b).j());
                        i5 = (-1879048193) & i5;
                    } else {
                        tVarA = tVar;
                    }
                    if ((i4 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                        jN = z3.a.a(mVarA, z3.b).n();
                        i10 &= -15;
                    } else {
                        jN = j4;
                    }
                    if ((i4 & 2048) != 0) {
                        i12 = 25;
                        x1VarD3 = o0.h.d(x3.h.h(25));
                        i10 &= -113;
                    } else {
                        i12 = 25;
                        x1VarD3 = x1Var3;
                    }
                    if ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                        x1Var9 = x1VarD3;
                        i14 = i5;
                        j10 = jN;
                        x1VarD4 = o0.h.d(x3.h.h(i12));
                        i13 = i6;
                        long j17 = j5;
                        tVar3 = tVarA;
                        x1Var10 = x1VarD2;
                        i15 = i10 & (-897);
                        j9 = j17;
                        eVar4 = eVar3;
                    } else {
                        x1Var9 = x1VarD3;
                        i13 = i6;
                        j9 = j5;
                        i14 = i5;
                        x1VarD4 = x1Var4;
                        tVar3 = tVarA;
                        x1Var10 = x1VarD2;
                        i15 = i10;
                        eVar4 = eVar3;
                        j10 = jN;
                    }
                }
                mVarA.H();
                final x1 x1Var13 = x1VarD4;
                if (w.P()) {
                    w.Y(-781827578, i14, i15, "com.disney.wdpro.fnb.commons.compose.ui.components.tabs.CustomTabs (CustomTabs.kt:44)");
                }
                objN2 = mVarA.N();
                aVar = m.a;
                if (objN2 == aVar.a()) {
                    objN2 = j4.i(Integer.valueOf(i13), (i4) null, 2, (Object) null);
                    mVarA.G(objN2);
                }
                b2Var = (b2) objN2;
                Unit unit2 = Unit.INSTANCE;
                if ((i14 & 896) == 256) {
                }
                objN3 = mVarA.N();
                if (z2) {
                    objN3 = new a(b2Var, i13, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new a(b2Var, i13, null);
                    mVarA.G(objN3);
                }
                z0.g(unit2, (Function2) objN3, mVarA, 6);
                float f2 = 8;
                androidx.compose.ui.e eVar6 = eVar4;
                final x1 x1Var14 = x1Var9;
                final long j18 = j9;
                x1Var8 = x1VarD;
                final long j19 = jK;
                int i22 = i13;
                final long j110 = jI;
                h9.b(((Number) b2Var.getValue()).intValue(), f2.e.a(p2.o(eVar4, x3.h.h(f2), x3.h.h(f2)), o0.h.a(50)), i0.b.k(), 0L, b.INSTANCE.b(), (Function2) null, v.e(-539146850, true, new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.d
                    public final Object invoke(Object obj, Object obj2) {
                        return i.i(list, b2Var, x1Var14, x1Var13, x1Var8, j18, x1Var10, tVar3, j10, function2, j19, j110, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, 1597824, 40);
                if (w.P()) {
                    w.X();
                }
                x1Var7 = x1Var13;
                mVar2 = mVarA;
                function3 = function2;
                i11 = i22;
                eVar2 = eVar6;
                x1Var6 = x1Var9;
                long j111 = j10;
                x1Var5 = x1Var10;
                j7 = j110;
                tVar2 = tVar3;
                j5 = j18;
                j8 = j111;
                j6 = j19;
            } else {
                mVarA.n();
                eVar2 = eVar;
                x1Var5 = x1Var2;
                x1Var6 = x1Var3;
                x1Var7 = x1Var4;
                mVar2 = mVarA;
                i11 = i6;
                function3 = function2;
                x1Var8 = x1VarD;
                j6 = jK;
                j7 = j3;
                tVar2 = tVar;
                j8 = j4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.e
                    public final Object invoke(Object obj, Object obj2) {
                        return i.m(eVar2, list, i11, function3, x1Var8, j6, j5, x1Var5, j7, tVar2, j8, x1Var6, x1Var7, i2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        i6 = i;
        i7 = i4 & 8;
        if (i7 != 0) {
            if ((i2 & 3072) == 0) {
                function2 = function1;
                if (mVarA.P(function2)) {
                    i8 = 2048;
                } else {
                    i8 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i5 |= i8;
            }
            if ((i2 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    x1VarD = x1Var;
                    if (mVarA.changed(x1VarD)) {
                    }
                    i5 |= i20;
                } else {
                    x1VarD = x1Var;
                }
                i5 |= i20;
            } else {
                x1VarD = x1Var;
            }
            if ((i2 & 196608) == 0) {
                jK = j;
                if ((i4 & 32) == 0) {
                    i17 = Streams.DEFAULT_BUFFER_SIZE;
                } else {
                    i17 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i17;
            } else {
                jK = j;
            }
            if ((i2 & 1572864) == 0) {
                j5 = j2;
                if ((i4 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i5 |= i16;
            } else {
                j5 = j2;
            }
            if ((i2 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !mVarA.changed(x1Var2)) ? 4194304 : 8388608;
            }
            if ((i2 & 100663296) != 0) {
                i5 |= ((i4 & 256) == 0 || !mVarA.x(j3)) ? 33554432 : 67108864;
            }
            if ((i2 & 805306368) != 0) {
                i5 |= ((i4 & 512) == 0 || !mVarA.changed(tVar)) ? 268435456 : 536870912;
            }
            if ((i3 & 6) == 0) {
                i9 = i3 | (((i4 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.x(j4)) ? 2 : 4);
            } else {
                i9 = i3;
            }
            if ((i3 & 48) != 0) {
                i9 |= ((i4 & 2048) == 0 || !mVarA.changed(x1Var3)) ? 16 : 32;
            }
            if ((i3 & 384) != 0) {
                i9 |= ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) == 0 || !mVarA.changed(x1Var4)) ? 128 : 256;
            }
            i10 = i9;
            if ((i5 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (mVarA.e(z, i5 & 1)) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if (i18 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i19 != 0) {
                        i6 = 0;
                    }
                    if (i7 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.c
                                public final Object invoke(Object obj) {
                                    return i.h((TabModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        x1VarD = o0.h.d(x3.h.h(25));
                    }
                    if ((i4 & 32) != 0) {
                        jK = z3.a.a(mVarA, z3.b).k();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        j5 = z3.a.a(mVarA, z3.b).j();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        x1VarD2 = o0.h.d(x3.h.h(25));
                        i5 &= -29360129;
                    } else {
                        x1VarD2 = x1Var2;
                    }
                    if ((i4 & 256) != 0) {
                        jI = z3.a.a(mVarA, z3.b).i();
                        i5 &= -234881025;
                    } else {
                        jI = j3;
                    }
                    if ((i4 & 512) != 0) {
                        tVarA = u.a(x3.h.h(2), z3.a.a(mVarA, z3.b).j());
                        i5 = (-1879048193) & i5;
                    } else {
                        tVarA = tVar;
                    }
                    if ((i4 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                        jN = z3.a.a(mVarA, z3.b).n();
                        i10 &= -15;
                    } else {
                        jN = j4;
                    }
                    if ((i4 & 2048) != 0) {
                        i12 = 25;
                        x1VarD3 = o0.h.d(x3.h.h(25));
                        i10 &= -113;
                    } else {
                        i12 = 25;
                        x1VarD3 = x1Var3;
                    }
                    if ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                        x1Var9 = x1VarD3;
                        i14 = i5;
                        j10 = jN;
                        x1VarD4 = o0.h.d(x3.h.h(i12));
                        i13 = i6;
                        long j112 = j5;
                        tVar3 = tVarA;
                        x1Var10 = x1VarD2;
                        i15 = i10 & (-897);
                        j9 = j112;
                        eVar4 = eVar3;
                    } else {
                        x1Var9 = x1VarD3;
                        i13 = i6;
                        j9 = j5;
                        i14 = i5;
                        x1VarD4 = x1Var4;
                        tVar3 = tVarA;
                        x1Var10 = x1VarD2;
                        i15 = i10;
                        eVar4 = eVar3;
                        j10 = jN;
                    }
                } else {
                    if (i18 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i19 != 0) {
                        i6 = 0;
                    }
                    if (i7 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.c
                                public final Object invoke(Object obj) {
                                    return i.h((TabModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        x1VarD = o0.h.d(x3.h.h(25));
                    }
                    if ((i4 & 32) != 0) {
                        jK = z3.a.a(mVarA, z3.b).k();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        j5 = z3.a.a(mVarA, z3.b).j();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        x1VarD2 = o0.h.d(x3.h.h(25));
                        i5 &= -29360129;
                    } else {
                        x1VarD2 = x1Var2;
                    }
                    if ((i4 & 256) != 0) {
                        jI = z3.a.a(mVarA, z3.b).i();
                        i5 &= -234881025;
                    } else {
                        jI = j3;
                    }
                    if ((i4 & 512) != 0) {
                        tVarA = u.a(x3.h.h(2), z3.a.a(mVarA, z3.b).j());
                        i5 = (-1879048193) & i5;
                    } else {
                        tVarA = tVar;
                    }
                    if ((i4 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                        jN = z3.a.a(mVarA, z3.b).n();
                        i10 &= -15;
                    } else {
                        jN = j4;
                    }
                    if ((i4 & 2048) != 0) {
                        i12 = 25;
                        x1VarD3 = o0.h.d(x3.h.h(25));
                        i10 &= -113;
                    } else {
                        i12 = 25;
                        x1VarD3 = x1Var3;
                    }
                    if ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                        x1Var9 = x1VarD3;
                        i14 = i5;
                        j10 = jN;
                        x1VarD4 = o0.h.d(x3.h.h(i12));
                        i13 = i6;
                        long j113 = j5;
                        tVar3 = tVarA;
                        x1Var10 = x1VarD2;
                        i15 = i10 & (-897);
                        j9 = j113;
                        eVar4 = eVar3;
                    } else {
                        x1Var9 = x1VarD3;
                        i13 = i6;
                        j9 = j5;
                        i14 = i5;
                        x1VarD4 = x1Var4;
                        tVar3 = tVarA;
                        x1Var10 = x1VarD2;
                        i15 = i10;
                        eVar4 = eVar3;
                        j10 = jN;
                    }
                }
                mVarA.H();
                final x1 x1Var15 = x1VarD4;
                if (w.P()) {
                    w.Y(-781827578, i14, i15, "com.disney.wdpro.fnb.commons.compose.ui.components.tabs.CustomTabs (CustomTabs.kt:44)");
                }
                objN2 = mVarA.N();
                aVar = m.a;
                if (objN2 == aVar.a()) {
                    objN2 = j4.i(Integer.valueOf(i13), (i4) null, 2, (Object) null);
                    mVarA.G(objN2);
                }
                b2Var = (b2) objN2;
                Unit unit3 = Unit.INSTANCE;
                if ((i14 & 896) == 256) {
                }
                objN3 = mVarA.N();
                if (z2) {
                    objN3 = new a(b2Var, i13, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new a(b2Var, i13, null);
                    mVarA.G(objN3);
                }
                z0.g(unit3, (Function2) objN3, mVarA, 6);
                float f3 = 8;
                androidx.compose.ui.e eVar7 = eVar4;
                final x1 x1Var16 = x1Var9;
                final long j114 = j9;
                x1Var8 = x1VarD;
                final long j115 = jK;
                int i23 = i13;
                final long j116 = jI;
                h9.b(((Number) b2Var.getValue()).intValue(), f2.e.a(p2.o(eVar4, x3.h.h(f3), x3.h.h(f3)), o0.h.a(50)), i0.b.k(), 0L, b.INSTANCE.b(), (Function2) null, v.e(-539146850, true, new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.d
                    public final Object invoke(Object obj, Object obj2) {
                        return i.i(list, b2Var, x1Var16, x1Var15, x1Var8, j114, x1Var10, tVar3, j10, function2, j115, j116, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, 1597824, 40);
                if (w.P()) {
                    w.X();
                }
                x1Var7 = x1Var15;
                mVar2 = mVarA;
                function3 = function2;
                i11 = i23;
                eVar2 = eVar7;
                x1Var6 = x1Var9;
                long j117 = j10;
                x1Var5 = x1Var10;
                j7 = j116;
                tVar2 = tVar3;
                j5 = j114;
                j8 = j117;
                j6 = j115;
            } else {
                mVarA.n();
                eVar2 = eVar;
                x1Var5 = x1Var2;
                x1Var6 = x1Var3;
                x1Var7 = x1Var4;
                mVar2 = mVarA;
                i11 = i6;
                function3 = function2;
                x1Var8 = x1VarD;
                j6 = jK;
                j7 = j3;
                tVar2 = tVar;
                j8 = j4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.e
                    public final Object invoke(Object obj, Object obj2) {
                        return i.m(eVar2, list, i11, function3, x1Var8, j6, j5, x1Var5, j7, tVar2, j8, x1Var6, x1Var7, i2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        function2 = function1;
        if ((i2 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                x1VarD = x1Var;
                if (mVarA.changed(x1VarD)) {
                }
                i5 |= i20;
            } else {
                x1VarD = x1Var;
            }
            i5 |= i20;
        } else {
            x1VarD = x1Var;
        }
        if ((i2 & 196608) == 0) {
            jK = j;
            if ((i4 & 32) == 0) {
                i17 = Streams.DEFAULT_BUFFER_SIZE;
            } else {
                i17 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i5 |= i17;
        } else {
            jK = j;
        }
        if ((i2 & 1572864) == 0) {
            j5 = j2;
            if ((i4 & 64) == 0) {
                i16 = 524288;
            } else {
                i16 = 524288;
            }
            i5 |= i16;
        } else {
            j5 = j2;
        }
        if ((i2 & 12582912) != 0) {
            i5 |= ((i4 & 128) == 0 || !mVarA.changed(x1Var2)) ? 4194304 : 8388608;
        }
        if ((i2 & 100663296) != 0) {
            i5 |= ((i4 & 256) == 0 || !mVarA.x(j3)) ? 33554432 : 67108864;
        }
        if ((i2 & 805306368) != 0) {
            i5 |= ((i4 & 512) == 0 || !mVarA.changed(tVar)) ? 268435456 : 536870912;
        }
        if ((i3 & 6) == 0) {
            i9 = i3 | (((i4 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.x(j4)) ? 2 : 4);
        } else {
            i9 = i3;
        }
        if ((i3 & 48) != 0) {
            i9 |= ((i4 & 2048) == 0 || !mVarA.changed(x1Var3)) ? 16 : 32;
        }
        if ((i3 & 384) != 0) {
            i9 |= ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) == 0 || !mVarA.changed(x1Var4)) ? 128 : 256;
        }
        i10 = i9;
        if ((i5 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (mVarA.e(z, i5 & 1)) {
            mVarA.Q();
            if ((i2 & 1) != 0) {
                if (i18 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i19 != 0) {
                    i6 = 0;
                }
                if (i7 != 0) {
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.c
                            public final Object invoke(Object obj) {
                                return i.h((TabModel) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function1) objN;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    x1VarD = o0.h.d(x3.h.h(25));
                }
                if ((i4 & 32) != 0) {
                    jK = z3.a.a(mVarA, z3.b).k();
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    j5 = z3.a.a(mVarA, z3.b).j();
                    i5 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    x1VarD2 = o0.h.d(x3.h.h(25));
                    i5 &= -29360129;
                } else {
                    x1VarD2 = x1Var2;
                }
                if ((i4 & 256) != 0) {
                    jI = z3.a.a(mVarA, z3.b).i();
                    i5 &= -234881025;
                } else {
                    jI = j3;
                }
                if ((i4 & 512) != 0) {
                    tVarA = u.a(x3.h.h(2), z3.a.a(mVarA, z3.b).j());
                    i5 = (-1879048193) & i5;
                } else {
                    tVarA = tVar;
                }
                if ((i4 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                    jN = z3.a.a(mVarA, z3.b).n();
                    i10 &= -15;
                } else {
                    jN = j4;
                }
                if ((i4 & 2048) != 0) {
                    i12 = 25;
                    x1VarD3 = o0.h.d(x3.h.h(25));
                    i10 &= -113;
                } else {
                    i12 = 25;
                    x1VarD3 = x1Var3;
                }
                if ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                    x1Var9 = x1VarD3;
                    i14 = i5;
                    j10 = jN;
                    x1VarD4 = o0.h.d(x3.h.h(i12));
                    i13 = i6;
                    long j118 = j5;
                    tVar3 = tVarA;
                    x1Var10 = x1VarD2;
                    i15 = i10 & (-897);
                    j9 = j118;
                    eVar4 = eVar3;
                } else {
                    x1Var9 = x1VarD3;
                    i13 = i6;
                    j9 = j5;
                    i14 = i5;
                    x1VarD4 = x1Var4;
                    tVar3 = tVarA;
                    x1Var10 = x1VarD2;
                    i15 = i10;
                    eVar4 = eVar3;
                    j10 = jN;
                }
            } else {
                if (i18 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i19 != 0) {
                    i6 = 0;
                }
                if (i7 != 0) {
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.c
                            public final Object invoke(Object obj) {
                                return i.h((TabModel) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function1) objN;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    x1VarD = o0.h.d(x3.h.h(25));
                }
                if ((i4 & 32) != 0) {
                    jK = z3.a.a(mVarA, z3.b).k();
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    j5 = z3.a.a(mVarA, z3.b).j();
                    i5 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    x1VarD2 = o0.h.d(x3.h.h(25));
                    i5 &= -29360129;
                } else {
                    x1VarD2 = x1Var2;
                }
                if ((i4 & 256) != 0) {
                    jI = z3.a.a(mVarA, z3.b).i();
                    i5 &= -234881025;
                } else {
                    jI = j3;
                }
                if ((i4 & 512) != 0) {
                    tVarA = u.a(x3.h.h(2), z3.a.a(mVarA, z3.b).j());
                    i5 = (-1879048193) & i5;
                } else {
                    tVarA = tVar;
                }
                if ((i4 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                    jN = z3.a.a(mVarA, z3.b).n();
                    i10 &= -15;
                } else {
                    jN = j4;
                }
                if ((i4 & 2048) != 0) {
                    i12 = 25;
                    x1VarD3 = o0.h.d(x3.h.h(25));
                    i10 &= -113;
                } else {
                    i12 = 25;
                    x1VarD3 = x1Var3;
                }
                if ((i4 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                    x1Var9 = x1VarD3;
                    i14 = i5;
                    j10 = jN;
                    x1VarD4 = o0.h.d(x3.h.h(i12));
                    i13 = i6;
                    long j119 = j5;
                    tVar3 = tVarA;
                    x1Var10 = x1VarD2;
                    i15 = i10 & (-897);
                    j9 = j119;
                    eVar4 = eVar3;
                } else {
                    x1Var9 = x1VarD3;
                    i13 = i6;
                    j9 = j5;
                    i14 = i5;
                    x1VarD4 = x1Var4;
                    tVar3 = tVarA;
                    x1Var10 = x1VarD2;
                    i15 = i10;
                    eVar4 = eVar3;
                    j10 = jN;
                }
            }
            mVarA.H();
            final x1 x1Var17 = x1VarD4;
            if (w.P()) {
                w.Y(-781827578, i14, i15, "com.disney.wdpro.fnb.commons.compose.ui.components.tabs.CustomTabs (CustomTabs.kt:44)");
            }
            objN2 = mVarA.N();
            aVar = m.a;
            if (objN2 == aVar.a()) {
                objN2 = j4.i(Integer.valueOf(i13), (i4) null, 2, (Object) null);
                mVarA.G(objN2);
            }
            b2Var = (b2) objN2;
            Unit unit4 = Unit.INSTANCE;
            if ((i14 & 896) == 256) {
            }
            objN3 = mVarA.N();
            if (z2) {
                objN3 = new a(b2Var, i13, null);
                mVarA.G(objN3);
            } else {
                objN3 = new a(b2Var, i13, null);
                mVarA.G(objN3);
            }
            z0.g(unit4, (Function2) objN3, mVarA, 6);
            float f4 = 8;
            androidx.compose.ui.e eVar8 = eVar4;
            final x1 x1Var18 = x1Var9;
            final long j1110 = j9;
            x1Var8 = x1VarD;
            final long j1111 = jK;
            int i24 = i13;
            final long j1112 = jI;
            h9.b(((Number) b2Var.getValue()).intValue(), f2.e.a(p2.o(eVar4, x3.h.h(f4), x3.h.h(f4)), o0.h.a(50)), i0.b.k(), 0L, b.INSTANCE.b(), (Function2) null, v.e(-539146850, true, new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.d
                public final Object invoke(Object obj, Object obj2) {
                    return i.i(list, b2Var, x1Var18, x1Var17, x1Var8, j1110, x1Var10, tVar3, j10, function2, j1111, j1112, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 1597824, 40);
            if (w.P()) {
                w.X();
            }
            x1Var7 = x1Var17;
            mVar2 = mVarA;
            function3 = function2;
            i11 = i24;
            eVar2 = eVar8;
            x1Var6 = x1Var9;
            long j1113 = j10;
            x1Var5 = x1Var10;
            j7 = j1112;
            tVar2 = tVar3;
            j5 = j1110;
            j8 = j1113;
            j6 = j1111;
        } else {
            mVarA.n();
            eVar2 = eVar;
            x1Var5 = x1Var2;
            x1Var6 = x1Var3;
            x1Var7 = x1Var4;
            mVar2 = mVarA;
            i11 = i6;
            function3 = function2;
            x1Var8 = x1VarD;
            j6 = jK;
            j7 = j3;
            tVar2 = tVar;
            j8 = j4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.e
                public final Object invoke(Object obj, Object obj2) {
                    return i.m(eVar2, list, i11, function3, x1Var8, j6, j5, x1Var5, j7, tVar2, j8, x1Var6, x1Var7, i2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(TabModel tabModel) {
        Intrinsics.checkNotNullParameter(tabModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16, types: [int] */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v3 */
    public static final Unit i(List list, final b2 b2Var, x1 x1Var, x1 x1Var2, x1 x1Var3, long j, x1 x1Var4, t tVar, long j2, final Function1 function1, final long j3, final long j4, m mVar, int i) {
        androidx.compose.ui.e eVarD;
        m mVar2 = mVar;
        ?? r4 = 1;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-539146850, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.tabs.CustomTabs.<anonymous> (CustomTabs.kt:59)");
            }
            final int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final TabModel tabModel = (TabModel) obj;
                final ?? r7 = ((Number) b2Var.getValue()).intValue() == i2 ? r4 : 0;
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                Object objN = mVar2.N();
                m.a aVar2 = m.a;
                if (objN == aVar2.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.f
                        public final Object invoke(Object obj2) {
                            return i.j((g0) obj2);
                        }
                    };
                    mVar2.G(objN);
                }
                androidx.compose.ui.e eVarF = g3.u.f(aVar, false, (Function1) objN, (int) r4, (Object) null);
                if (r7 != 0) {
                    eVarD = androidx.compose.foundation.h.d(f2.e.a(eVarF, i2 == 0 ? x1Var : i2 == list.size() - r4 ? x1Var2 : x1Var3), j, (x1) null, 2, (Object) null);
                } else {
                    eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.m.g(f2.e.a(eVarF, i2 == 0 ? x1Var : i2 == list.size() - r4 ? x1Var2 : x1Var4), tVar, i2 == 0 ? x1Var : i2 == list.size() - r4 ? x1Var2 : x1Var4), j2, (x1) null, 2, (Object) null);
                }
                boolean zW = mVar2.w(i2) | mVar2.changed(function1) | mVar2.changed(tabModel);
                Object objN2 = mVar2.N();
                if (zW || objN2 == aVar2.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.g
                        public final Object invoke() {
                            return i.k(b2Var, i2, function1, tabModel);
                        }
                    };
                    mVar2.G(objN2);
                }
                z8.e((boolean) r7, (Function0) objN2, eVarD, false, v.e(-845468409, (boolean) r4, new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.h
                    public final Object invoke(Object obj2, Object obj3) {
                        return i.l(tabModel, r7, j3, j4, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar2, 54), (Function2) null, (f0.m) null, 0L, 0L, mVar2, 24576, 488);
                mVar2 = mVar;
                i2 = i3;
                r4 = r4 == true ? 1 : 0;
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(b2 b2Var, int i, Function1 function1, TabModel tabModel) {
        b2Var.setValue(Integer.valueOf(i));
        function1.invoke(tabModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(TabModel tabModel, boolean z, long j, long j2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-845468409, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.tabs.CustomTabs.<anonymous>.<anonymous>.<anonymous> (CustomTabs.kt:97)");
            }
            String text = tabModel.getText();
            g3 g3VarA = z3.a.c(mVar, z3.b).a();
            oa.l(text, (androidx.compose.ui.e) null, z ? j : j2, x3.w.i(12), (z) null, e0.b.b(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarA, mVar, 199680, 0, 65490);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.e eVar, List list, int i, Function1 function1, x1 x1Var, long j, long j2, x1 x1Var2, long j3, t tVar, long j4, x1 x1Var3, x1 x1Var4, int i2, int i3, int i4, m mVar, int i5) {
        g(eVar, list, i, function1, x1Var, j, j2, x1Var2, j3, tVar, j4, x1Var3, x1Var4, mVar, b3.a(i2 | 1), b3.a(i3), i4);
        return Unit.INSTANCE;
    }
}

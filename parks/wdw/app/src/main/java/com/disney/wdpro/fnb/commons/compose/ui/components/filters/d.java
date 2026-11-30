package com.disney.wdpro.fnb.commons.compose.ui.components.filters;

import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aW\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filterToggleModel", "", "groupPosition", "groupTotal", "Lkotlin/Function1;", "", "onClick", "d", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/s2;Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;IILkotlin/jvm/functions/Function1;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilterToggleButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterToggleButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/FilterToggleButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,43:1\n113#2:44\n1282#3,6:45\n1282#3,6:51\n1282#3,6:57\n1282#3,6:63\n*S KotlinDebug\n*F\n+ 1 FilterToggleButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/FilterToggleButtonKt\n*L\n22#1:44\n26#1:45,6\n28#1:51,6\n29#1:57,6\n39#1:63,6\n*E\n"})
public final class d {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleButtonKt$FilterToggleButton$2$1", f = "FilterToggleButton.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FilterToggleModel $filterToggleModel;
        final /* synthetic */ b2<FilterToggleModel> $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b2<FilterToggleModel> b2Var, FilterToggleModel filterToggleModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$state = b2Var;
            this.$filterToggleModel = filterToggleModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$state, this.$filterToggleModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$state.setValue(this.$filterToggleModel);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0144  */
    /* JADX WARN: Code duplicated, block: B:104:0x014f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0164  */
    /* JADX WARN: Code duplicated, block: B:110:0x0176  */
    /* JADX WARN: Code duplicated, block: B:112:0x017c  */
    /* JADX WARN: Code duplicated, block: B:118:0x018b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0191  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:134:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:90:0x011c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0120  */
    /* JADX WARN: Code duplicated, block: B:94:0x0123  */
    /* JADX WARN: Code duplicated, block: B:96:0x0127  */
    /* JADX WARN: Code duplicated, block: B:98:0x0133  */
    public static final void d(@Nullable androidx.compose.ui.e eVar, @Nullable s2 s2Var, @Nullable FilterToggleModel filterToggleModel, int i, int i2, @Nullable Function1<? super FilterToggleModel, Unit> function1, @Nullable n1.m mVar, final int i3, final int i4) {
        androidx.compose.ui.e eVar2;
        int i5;
        s2 s2VarF;
        FilterToggleModel filterToggleModel2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        final Function1<? super FilterToggleModel, Unit> function2;
        int i13;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final int i14;
        final int i15;
        final Function1<? super FilterToggleModel, Unit> function3;
        final s2 s2Var2;
        final FilterToggleModel filterToggleModel3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        FilterToggleModel filterToggleModel4;
        int i16;
        int i17;
        Object objN;
        Object objN2;
        n1.m.a aVar;
        final b2 b2Var;
        boolean z2;
        Object objN3;
        boolean z3;
        Object objN4;
        n1.m mVarA = mVar.A(71999402);
        int i18 = i4 & 1;
        if (i18 != 0) {
            i5 = i3 | 6;
            eVar2 = eVar;
        } else if ((i3 & 6) == 0) {
            eVar2 = eVar;
            i5 = (mVarA.changed(eVar2) ? 4 : 2) | i3;
        } else {
            eVar2 = eVar;
            i5 = i3;
        }
        int i19 = i4 & 2;
        if (i19 == 0) {
            if ((i3 & 48) == 0) {
                s2VarF = s2Var;
                i5 |= mVarA.changed(s2VarF) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    filterToggleModel2 = filterToggleModel;
                    int i20 = mVarA.changed(filterToggleModel2) ? 256 : 128;
                    i5 |= i20;
                } else {
                    filterToggleModel2 = filterToggleModel;
                }
                i5 |= i20;
            } else {
                filterToggleModel2 = filterToggleModel;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    i7 = i;
                    if (mVarA.w(i7)) {
                        i8 = 2048;
                    } else {
                        i8 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i5 |= i8;
                }
                i9 = i4 & 16;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        i10 = i2;
                        if (mVarA.w(i10)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= 196608;
                        function2 = function1;
                    } else {
                        function2 = function1;
                        if ((i3 & 196608) == 0) {
                            if (mVarA.P(function2)) {
                                i13 = 131072;
                            } else {
                                i13 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i5 |= i13;
                        }
                    }
                    if ((i5 & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0 || mVarA.p()) {
                            if (i18 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i19 != 0) {
                                s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                            }
                            if ((i4 & 4) != 0) {
                                filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                                i5 &= -897;
                            } else {
                                filterToggleModel4 = filterToggleModel2;
                            }
                            if (i6 != 0) {
                                i7 = -1;
                            }
                            if (i9 != 0) {
                                i10 = 0;
                            }
                            if (i12 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                        public final Object invoke(Object obj) {
                                            return d.e((FilterToggleModel) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function1) objN;
                            }
                            i16 = i10;
                            i17 = i7;
                            filterToggleModel2 = filterToggleModel4;
                        } else {
                            mVarA.n();
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                            }
                            eVar4 = eVar2;
                            i16 = i10;
                            i17 = i7;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(71999402, i5, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleButton (FilterToggleButton.kt:26)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = j4.i(filterToggleModel2, (i4) null, 2, (Object) null);
                            mVarA.G(objN2);
                        }
                        b2Var = (b2) objN2;
                        z2 = (((i5 & 896) ^ 384) <= 256 && mVarA.changed(filterToggleModel2)) || (i5 & 384) == 256;
                        objN3 = mVarA.N();
                        if (z2 || objN3 == aVar.a()) {
                            objN3 = new a(b2Var, filterToggleModel2, null);
                            mVarA.G(objN3);
                        }
                        z0.g(filterToggleModel2, (Function2) objN3, mVarA, (i5 >> 6) & 14);
                        z3 = (458752 & i5) == 131072;
                        objN4 = mVarA.N();
                        if (z3 || objN4 == aVar.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                                public final Object invoke(Object obj) {
                                    return d.f(b2Var, function2, (FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        d0.g(eVar4, s2VarF, filterToggleModel2, i17, i16, (Function1) objN4, mVarA, i5 & 65534, 0);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar3 = eVar4;
                        i15 = i17;
                        i14 = i16;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        i14 = i10;
                        i15 = i7;
                    }
                    function3 = function2;
                    s2Var2 = s2VarF;
                    filterToggleModel3 = filterToggleModel2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.g(eVar3, s2Var2, filterToggleModel3, i15, i14, function3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 24576;
                i10 = i2;
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                    function2 = function1;
                } else {
                    function2 = function1;
                    if ((i3 & 196608) == 0) {
                        if (mVarA.P(function2)) {
                            i13 = 131072;
                        } else {
                            i13 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i5 |= i13;
                    }
                }
                if ((i5 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                            i5 &= -897;
                        } else {
                            filterToggleModel4 = filterToggleModel2;
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i10 = 0;
                        }
                        if (i12 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                    public final Object invoke(Object obj) {
                                        return d.e((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        }
                        i16 = i10;
                        i17 = i7;
                        filterToggleModel2 = filterToggleModel4;
                    } else {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                            i5 &= -897;
                        } else {
                            filterToggleModel4 = filterToggleModel2;
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i10 = 0;
                        }
                        if (i12 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                    public final Object invoke(Object obj) {
                                        return d.e((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        }
                        i16 = i10;
                        i17 = i7;
                        filterToggleModel2 = filterToggleModel4;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(71999402, i5, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleButton (FilterToggleButton.kt:26)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = j4.i(filterToggleModel2, (i4) null, 2, (Object) null);
                        mVarA.G(objN2);
                    }
                    b2Var = (b2) objN2;
                    if (((i5 & 896) ^ 384) <= 256) {
                    }
                    objN3 = mVarA.N();
                    if (z2) {
                        objN3 = new a(b2Var, filterToggleModel2, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new a(b2Var, filterToggleModel2, null);
                        mVarA.G(objN3);
                    }
                    z0.g(filterToggleModel2, (Function2) objN3, mVarA, (i5 >> 6) & 14);
                    if ((458752 & i5) == 131072) {
                    }
                    objN4 = mVarA.N();
                    if (z3) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                            public final Object invoke(Object obj) {
                                return d.f(b2Var, function2, (FilterToggleModel) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                            public final Object invoke(Object obj) {
                                return d.f(b2Var, function2, (FilterToggleModel) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    d0.g(eVar4, s2VarF, filterToggleModel2, i17, i16, (Function1) objN4, mVarA, i5 & 65534, 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar4;
                    i15 = i17;
                    i14 = i16;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    i14 = i10;
                    i15 = i7;
                }
                function3 = function2;
                s2Var2 = s2VarF;
                filterToggleModel3 = filterToggleModel2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.g(eVar3, s2Var2, filterToggleModel3, i15, i14, function3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            i7 = i;
            i9 = i4 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    i10 = i2;
                    if (mVarA.w(i10)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                    function2 = function1;
                } else {
                    function2 = function1;
                    if ((i3 & 196608) == 0) {
                        if (mVarA.P(function2)) {
                            i13 = 131072;
                        } else {
                            i13 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i5 |= i13;
                    }
                }
                if ((i5 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                            i5 &= -897;
                        } else {
                            filterToggleModel4 = filterToggleModel2;
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i10 = 0;
                        }
                        if (i12 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                    public final Object invoke(Object obj) {
                                        return d.e((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        }
                        i16 = i10;
                        i17 = i7;
                        filterToggleModel2 = filterToggleModel4;
                    } else {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                            i5 &= -897;
                        } else {
                            filterToggleModel4 = filterToggleModel2;
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i10 = 0;
                        }
                        if (i12 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                    public final Object invoke(Object obj) {
                                        return d.e((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        }
                        i16 = i10;
                        i17 = i7;
                        filterToggleModel2 = filterToggleModel4;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(71999402, i5, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleButton (FilterToggleButton.kt:26)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = j4.i(filterToggleModel2, (i4) null, 2, (Object) null);
                        mVarA.G(objN2);
                    }
                    b2Var = (b2) objN2;
                    if (((i5 & 896) ^ 384) <= 256) {
                    }
                    objN3 = mVarA.N();
                    if (z2) {
                        objN3 = new a(b2Var, filterToggleModel2, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new a(b2Var, filterToggleModel2, null);
                        mVarA.G(objN3);
                    }
                    z0.g(filterToggleModel2, (Function2) objN3, mVarA, (i5 >> 6) & 14);
                    if ((458752 & i5) == 131072) {
                    }
                    objN4 = mVarA.N();
                    if (z3) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                            public final Object invoke(Object obj) {
                                return d.f(b2Var, function2, (FilterToggleModel) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                            public final Object invoke(Object obj) {
                                return d.f(b2Var, function2, (FilterToggleModel) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    d0.g(eVar4, s2VarF, filterToggleModel2, i17, i16, (Function1) objN4, mVarA, i5 & 65534, 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar4;
                    i15 = i17;
                    i14 = i16;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    i14 = i10;
                    i15 = i7;
                }
                function3 = function2;
                s2Var2 = s2VarF;
                filterToggleModel3 = filterToggleModel2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.g(eVar3, s2Var2, filterToggleModel3, i15, i14, function3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            i10 = i2;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
                function2 = function1;
            } else {
                function2 = function1;
                if ((i3 & 196608) == 0) {
                    if (mVarA.P(function2)) {
                        i13 = 131072;
                    } else {
                        i13 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i13;
                }
            }
            if ((i5 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        i5 &= -897;
                    } else {
                        filterToggleModel4 = filterToggleModel2;
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i10 = 0;
                    }
                    if (i12 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                public final Object invoke(Object obj) {
                                    return d.e((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    i16 = i10;
                    i17 = i7;
                    filterToggleModel2 = filterToggleModel4;
                } else {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        i5 &= -897;
                    } else {
                        filterToggleModel4 = filterToggleModel2;
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i10 = 0;
                    }
                    if (i12 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                public final Object invoke(Object obj) {
                                    return d.e((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    i16 = i10;
                    i17 = i7;
                    filterToggleModel2 = filterToggleModel4;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(71999402, i5, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleButton (FilterToggleButton.kt:26)");
                }
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = j4.i(filterToggleModel2, (i4) null, 2, (Object) null);
                    mVarA.G(objN2);
                }
                b2Var = (b2) objN2;
                if (((i5 & 896) ^ 384) <= 256) {
                }
                objN3 = mVarA.N();
                if (z2) {
                    objN3 = new a(b2Var, filterToggleModel2, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new a(b2Var, filterToggleModel2, null);
                    mVarA.G(objN3);
                }
                z0.g(filterToggleModel2, (Function2) objN3, mVarA, (i5 >> 6) & 14);
                if ((458752 & i5) == 131072) {
                }
                objN4 = mVarA.N();
                if (z3) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                        public final Object invoke(Object obj) {
                            return d.f(b2Var, function2, (FilterToggleModel) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                        public final Object invoke(Object obj) {
                            return d.f(b2Var, function2, (FilterToggleModel) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                d0.g(eVar4, s2VarF, filterToggleModel2, i17, i16, (Function1) objN4, mVarA, i5 & 65534, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                i15 = i17;
                i14 = i16;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                i14 = i10;
                i15 = i7;
            }
            function3 = function2;
            s2Var2 = s2VarF;
            filterToggleModel3 = filterToggleModel2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.g(eVar3, s2Var2, filterToggleModel3, i15, i14, function3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        s2VarF = s2Var;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                filterToggleModel2 = filterToggleModel;
                if (mVarA.changed(filterToggleModel2)) {
                }
                i5 |= i20;
            } else {
                filterToggleModel2 = filterToggleModel;
            }
            i5 |= i20;
        } else {
            filterToggleModel2 = filterToggleModel;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                i7 = i;
                if (mVarA.w(i7)) {
                    i8 = 2048;
                } else {
                    i8 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i5 |= i8;
            }
            i9 = i4 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    i10 = i2;
                    if (mVarA.w(i10)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                    function2 = function1;
                } else {
                    function2 = function1;
                    if ((i3 & 196608) == 0) {
                        if (mVarA.P(function2)) {
                            i13 = 131072;
                        } else {
                            i13 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i5 |= i13;
                    }
                }
                if ((i5 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                            i5 &= -897;
                        } else {
                            filterToggleModel4 = filterToggleModel2;
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i10 = 0;
                        }
                        if (i12 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                    public final Object invoke(Object obj) {
                                        return d.e((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        }
                        i16 = i10;
                        i17 = i7;
                        filterToggleModel2 = filterToggleModel4;
                    } else {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                            i5 &= -897;
                        } else {
                            filterToggleModel4 = filterToggleModel2;
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i10 = 0;
                        }
                        if (i12 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                    public final Object invoke(Object obj) {
                                        return d.e((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        }
                        i16 = i10;
                        i17 = i7;
                        filterToggleModel2 = filterToggleModel4;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(71999402, i5, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleButton (FilterToggleButton.kt:26)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = j4.i(filterToggleModel2, (i4) null, 2, (Object) null);
                        mVarA.G(objN2);
                    }
                    b2Var = (b2) objN2;
                    if (((i5 & 896) ^ 384) <= 256) {
                    }
                    objN3 = mVarA.N();
                    if (z2) {
                        objN3 = new a(b2Var, filterToggleModel2, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new a(b2Var, filterToggleModel2, null);
                        mVarA.G(objN3);
                    }
                    z0.g(filterToggleModel2, (Function2) objN3, mVarA, (i5 >> 6) & 14);
                    if ((458752 & i5) == 131072) {
                    }
                    objN4 = mVarA.N();
                    if (z3) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                            public final Object invoke(Object obj) {
                                return d.f(b2Var, function2, (FilterToggleModel) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                            public final Object invoke(Object obj) {
                                return d.f(b2Var, function2, (FilterToggleModel) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    d0.g(eVar4, s2VarF, filterToggleModel2, i17, i16, (Function1) objN4, mVarA, i5 & 65534, 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar4;
                    i15 = i17;
                    i14 = i16;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    i14 = i10;
                    i15 = i7;
                }
                function3 = function2;
                s2Var2 = s2VarF;
                filterToggleModel3 = filterToggleModel2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.g(eVar3, s2Var2, filterToggleModel3, i15, i14, function3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            i10 = i2;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
                function2 = function1;
            } else {
                function2 = function1;
                if ((i3 & 196608) == 0) {
                    if (mVarA.P(function2)) {
                        i13 = 131072;
                    } else {
                        i13 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i13;
                }
            }
            if ((i5 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        i5 &= -897;
                    } else {
                        filterToggleModel4 = filterToggleModel2;
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i10 = 0;
                    }
                    if (i12 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                public final Object invoke(Object obj) {
                                    return d.e((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    i16 = i10;
                    i17 = i7;
                    filterToggleModel2 = filterToggleModel4;
                } else {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        i5 &= -897;
                    } else {
                        filterToggleModel4 = filterToggleModel2;
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i10 = 0;
                    }
                    if (i12 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                public final Object invoke(Object obj) {
                                    return d.e((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    i16 = i10;
                    i17 = i7;
                    filterToggleModel2 = filterToggleModel4;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(71999402, i5, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleButton (FilterToggleButton.kt:26)");
                }
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = j4.i(filterToggleModel2, (i4) null, 2, (Object) null);
                    mVarA.G(objN2);
                }
                b2Var = (b2) objN2;
                if (((i5 & 896) ^ 384) <= 256) {
                }
                objN3 = mVarA.N();
                if (z2) {
                    objN3 = new a(b2Var, filterToggleModel2, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new a(b2Var, filterToggleModel2, null);
                    mVarA.G(objN3);
                }
                z0.g(filterToggleModel2, (Function2) objN3, mVarA, (i5 >> 6) & 14);
                if ((458752 & i5) == 131072) {
                }
                objN4 = mVarA.N();
                if (z3) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                        public final Object invoke(Object obj) {
                            return d.f(b2Var, function2, (FilterToggleModel) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                        public final Object invoke(Object obj) {
                            return d.f(b2Var, function2, (FilterToggleModel) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                d0.g(eVar4, s2VarF, filterToggleModel2, i17, i16, (Function1) objN4, mVarA, i5 & 65534, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                i15 = i17;
                i14 = i16;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                i14 = i10;
                i15 = i7;
            }
            function3 = function2;
            s2Var2 = s2VarF;
            filterToggleModel3 = filterToggleModel2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.g(eVar3, s2Var2, filterToggleModel3, i15, i14, function3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        i7 = i;
        i9 = i4 & 16;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                i10 = i2;
                if (mVarA.w(i10)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
                function2 = function1;
            } else {
                function2 = function1;
                if ((i3 & 196608) == 0) {
                    if (mVarA.P(function2)) {
                        i13 = 131072;
                    } else {
                        i13 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i13;
                }
            }
            if ((i5 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        i5 &= -897;
                    } else {
                        filterToggleModel4 = filterToggleModel2;
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i10 = 0;
                    }
                    if (i12 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                public final Object invoke(Object obj) {
                                    return d.e((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    i16 = i10;
                    i17 = i7;
                    filterToggleModel2 = filterToggleModel4;
                } else {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        i5 &= -897;
                    } else {
                        filterToggleModel4 = filterToggleModel2;
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i10 = 0;
                    }
                    if (i12 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                                public final Object invoke(Object obj) {
                                    return d.e((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    i16 = i10;
                    i17 = i7;
                    filterToggleModel2 = filterToggleModel4;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(71999402, i5, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleButton (FilterToggleButton.kt:26)");
                }
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = j4.i(filterToggleModel2, (i4) null, 2, (Object) null);
                    mVarA.G(objN2);
                }
                b2Var = (b2) objN2;
                if (((i5 & 896) ^ 384) <= 256) {
                }
                objN3 = mVarA.N();
                if (z2) {
                    objN3 = new a(b2Var, filterToggleModel2, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new a(b2Var, filterToggleModel2, null);
                    mVarA.G(objN3);
                }
                z0.g(filterToggleModel2, (Function2) objN3, mVarA, (i5 >> 6) & 14);
                if ((458752 & i5) == 131072) {
                }
                objN4 = mVarA.N();
                if (z3) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                        public final Object invoke(Object obj) {
                            return d.f(b2Var, function2, (FilterToggleModel) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                        public final Object invoke(Object obj) {
                            return d.f(b2Var, function2, (FilterToggleModel) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                d0.g(eVar4, s2VarF, filterToggleModel2, i17, i16, (Function1) objN4, mVarA, i5 & 65534, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                i15 = i17;
                i14 = i16;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                i14 = i10;
                i15 = i7;
            }
            function3 = function2;
            s2Var2 = s2VarF;
            filterToggleModel3 = filterToggleModel2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.g(eVar3, s2Var2, filterToggleModel3, i15, i14, function3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        i10 = i2;
        i12 = i4 & 32;
        if (i12 != 0) {
            i5 |= 196608;
            function2 = function1;
        } else {
            function2 = function1;
            if ((i3 & 196608) == 0) {
                if (mVarA.P(function2)) {
                    i13 = 131072;
                } else {
                    i13 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i13;
            }
        }
        if ((i5 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i5 & 1)) {
            mVarA.Q();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i19 != 0) {
                    s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                }
                if ((i4 & 4) != 0) {
                    filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                    i5 &= -897;
                } else {
                    filterToggleModel4 = filterToggleModel2;
                }
                if (i6 != 0) {
                    i7 = -1;
                }
                if (i9 != 0) {
                    i10 = 0;
                }
                if (i12 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                            public final Object invoke(Object obj) {
                                return d.e((FilterToggleModel) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function1) objN;
                }
                i16 = i10;
                i17 = i7;
                filterToggleModel2 = filterToggleModel4;
            } else {
                if (i18 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i19 != 0) {
                    s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
                }
                if ((i4 & 4) != 0) {
                    filterToggleModel4 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                    i5 &= -897;
                } else {
                    filterToggleModel4 = filterToggleModel2;
                }
                if (i6 != 0) {
                    i7 = -1;
                }
                if (i9 != 0) {
                    i10 = 0;
                }
                if (i12 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a
                            public final Object invoke(Object obj) {
                                return d.e((FilterToggleModel) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function1) objN;
                }
                i16 = i10;
                i17 = i7;
                filterToggleModel2 = filterToggleModel4;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(71999402, i5, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleButton (FilterToggleButton.kt:26)");
            }
            objN2 = mVarA.N();
            aVar = n1.m.a;
            if (objN2 == aVar.a()) {
                objN2 = j4.i(filterToggleModel2, (i4) null, 2, (Object) null);
                mVarA.G(objN2);
            }
            b2Var = (b2) objN2;
            if (((i5 & 896) ^ 384) <= 256) {
            }
            objN3 = mVarA.N();
            if (z2) {
                objN3 = new a(b2Var, filterToggleModel2, null);
                mVarA.G(objN3);
            } else {
                objN3 = new a(b2Var, filterToggleModel2, null);
                mVarA.G(objN3);
            }
            z0.g(filterToggleModel2, (Function2) objN3, mVarA, (i5 >> 6) & 14);
            if ((458752 & i5) == 131072) {
            }
            objN4 = mVarA.N();
            if (z3) {
                objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                    public final Object invoke(Object obj) {
                        return d.f(b2Var, function2, (FilterToggleModel) obj);
                    }
                };
                mVarA.G(objN4);
            } else {
                objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b
                    public final Object invoke(Object obj) {
                        return d.f(b2Var, function2, (FilterToggleModel) obj);
                    }
                };
                mVarA.G(objN4);
            }
            d0.g(eVar4, s2VarF, filterToggleModel2, i17, i16, (Function1) objN4, mVarA, i5 & 65534, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
            i15 = i17;
            i14 = i16;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            i14 = i10;
            i15 = i7;
        }
        function3 = function2;
        s2Var2 = s2VarF;
        filterToggleModel3 = filterToggleModel2;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.g(eVar3, s2Var2, filterToggleModel3, i15, i14, function3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(FilterToggleModel filterToggleModel) {
        Intrinsics.checkNotNullParameter(filterToggleModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(b2 b2Var, Function1 function1, FilterToggleModel filterToggleModel) {
        Intrinsics.checkNotNullParameter(filterToggleModel, "it");
        b2Var.setValue(FilterToggleModel.b((FilterToggleModel) b2Var.getValue(), null, null, !((FilterToggleModel) b2Var.getValue()).getEnabled(), false, 11, null));
        function1.invoke(filterToggleModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.e eVar, s2 s2Var, FilterToggleModel filterToggleModel, int i, int i2, Function1 function1, int i3, int i4, n1.m mVar, int i5) {
        d(eVar, s2Var, filterToggleModel, i, i2, function1, mVar, b3.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}

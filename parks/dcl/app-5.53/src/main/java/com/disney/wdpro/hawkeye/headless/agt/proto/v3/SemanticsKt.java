package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SemanticsKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\nJ*\u0010\u000b\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt;", "", "()V", "actionMappings", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeactionMappings", "stateMappings", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl;", "-initializestateMappings", "ActionMappingsKt", "Dsl", "StateMappingsKt", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SemanticsKt {
    public static final SemanticsKt INSTANCE = new SemanticsKt();

    /* JADX INFO: compiled from: SemanticsKt.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 )2\u00020\u0001:\u0003()*B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0001J%\u0010\u0011\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0013\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u0014J%\u0010\u0011\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0013\u001a\u00020\fH\u0007¢\u0006\u0002\b\u0015J+\u0010\u0016\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0007¢\u0006\u0002\b\u0019J+\u0010\u0016\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0007¢\u0006\u0002\b\u001aJ\u001d\u0010\u001b\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\b\u001cJ\u001d\u0010\u001b\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0006H\u0007¢\u0006\u0002\b\u001dJ&\u0010\u001e\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0013\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\b\u001fJ,\u0010\u001e\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0087\n¢\u0006\u0002\b J&\u0010\u001e\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0013\u001a\u00020\fH\u0087\n¢\u0006\u0002\b!J,\u0010\u001e\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0087\n¢\u0006\u0002\b\"J.\u0010#\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b&J.\u0010#\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\fH\u0087\u0002¢\u0006\u0002\b'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00068F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006+"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$Builder;)V", "actionMappings", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl$ActionMappingsProxy;", "getActionMappings", "()Lcom/google/protobuf/kotlin/DslList;", "stateMappings", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl$StateMappingsProxy;", "getStateMappings", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "add", "", "value", "addActionMappings", "addStateMappings", "addAll", "values", "", "addAllActionMappings", "addAllStateMappings", "clear", "clearActionMappings", "clearStateMappings", "plusAssign", "plusAssignActionMappings", "plusAssignAllActionMappings", "plusAssignStateMappings", "plusAssignAllStateMappings", "set", "index", "", "setActionMappings", "setStateMappings", "ActionMappingsProxy", "Companion", "StateMappingsProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SemanticsOuterClass.Semantics.Builder _builder;

        public /* synthetic */ Dsl(SemanticsOuterClass.Semantics.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(SemanticsOuterClass.Semantics.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: SemanticsKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(SemanticsOuterClass.Semantics.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ SemanticsOuterClass.Semantics _build() throws UninitializedMessageException {
            SemanticsOuterClass.Semantics semanticsM9596build = this._builder.m9596build();
            Intrinsics.checkNotNullExpressionValue(semanticsM9596build, "_builder.build()");
            return semanticsM9596build;
        }

        /* JADX INFO: compiled from: SemanticsKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl$ActionMappingsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class ActionMappingsProxy extends DslProxy {
            private ActionMappingsProxy() {
            }
        }

        public final /* synthetic */ DslList getActionMappings() {
            List<SemanticsOuterClass.Semantics.ActionMappings> actionMappingsList = this._builder.getActionMappingsList();
            Intrinsics.checkNotNullExpressionValue(actionMappingsList, "_builder.getActionMappingsList()");
            return new DslList(actionMappingsList);
        }

        @JvmName(name = "addActionMappings")
        public final /* synthetic */ void addActionMappings(DslList dslList, SemanticsOuterClass.Semantics.ActionMappings value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addActionMappings(value);
        }

        @JvmName(name = "plusAssignActionMappings")
        public final /* synthetic */ void plusAssignActionMappings(DslList<SemanticsOuterClass.Semantics.ActionMappings, ActionMappingsProxy> dslList, SemanticsOuterClass.Semantics.ActionMappings value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addActionMappings(dslList, value);
        }

        @JvmName(name = "addAllActionMappings")
        public final /* synthetic */ void addAllActionMappings(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllActionMappings(values);
        }

        @JvmName(name = "plusAssignAllActionMappings")
        public final /* synthetic */ void plusAssignAllActionMappings(DslList<SemanticsOuterClass.Semantics.ActionMappings, ActionMappingsProxy> dslList, Iterable<SemanticsOuterClass.Semantics.ActionMappings> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllActionMappings(dslList, values);
        }

        @JvmName(name = "setActionMappings")
        public final /* synthetic */ void setActionMappings(DslList dslList, int i, SemanticsOuterClass.Semantics.ActionMappings value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setActionMappings(i, value);
        }

        @JvmName(name = "clearActionMappings")
        public final /* synthetic */ void clearActionMappings(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearActionMappings();
        }

        /* JADX INFO: compiled from: SemanticsKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl$StateMappingsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class StateMappingsProxy extends DslProxy {
            private StateMappingsProxy() {
            }
        }

        public final /* synthetic */ DslList getStateMappings() {
            List<SemanticsOuterClass.Semantics.StateMappings> stateMappingsList = this._builder.getStateMappingsList();
            Intrinsics.checkNotNullExpressionValue(stateMappingsList, "_builder.getStateMappingsList()");
            return new DslList(stateMappingsList);
        }

        @JvmName(name = "addStateMappings")
        public final /* synthetic */ void addStateMappings(DslList dslList, SemanticsOuterClass.Semantics.StateMappings value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addStateMappings(value);
        }

        @JvmName(name = "plusAssignStateMappings")
        public final /* synthetic */ void plusAssignStateMappings(DslList<SemanticsOuterClass.Semantics.StateMappings, StateMappingsProxy> dslList, SemanticsOuterClass.Semantics.StateMappings value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addStateMappings(dslList, value);
        }

        @JvmName(name = "addAllStateMappings")
        public final /* synthetic */ void addAllStateMappings(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllStateMappings(values);
        }

        @JvmName(name = "plusAssignAllStateMappings")
        public final /* synthetic */ void plusAssignAllStateMappings(DslList<SemanticsOuterClass.Semantics.StateMappings, StateMappingsProxy> dslList, Iterable<SemanticsOuterClass.Semantics.StateMappings> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllStateMappings(dslList, values);
        }

        @JvmName(name = "setStateMappings")
        public final /* synthetic */ void setStateMappings(DslList dslList, int i, SemanticsOuterClass.Semantics.StateMappings value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setStateMappings(i, value);
        }

        @JvmName(name = "clearStateMappings")
        public final /* synthetic */ void clearStateMappings(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearStateMappings();
        }
    }

    private SemanticsKt() {
    }

    /* JADX INFO: compiled from: SemanticsKt.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt;", "", "()V", "directive", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializedirective", "DirectiveKt", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ActionMappingsKt {
        public static final ActionMappingsKt INSTANCE = new ActionMappingsKt();

        /* JADX INFO: compiled from: SemanticsKt.kt */
        @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002,-B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u001cJ%\u0010\u001d\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u001eJ+\u0010\u001f\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070!H\u0007¢\u0006\u0002\b\"J\u001d\u0010#\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\b$J&\u0010%\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\b&J,\u0010%\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070!H\u0087\n¢\u0006\u0002\b'J.\u0010(\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010)\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006."}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Builder;)V", "actions", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$ActionsEnum;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl$ActionsProxy;", "getActions", "()Lcom/google/protobuf/kotlin/DslList;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", "directive", "getDirective", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", "setDirective", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;)V", "typeCase", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$TypeCase;", "getTypeCase", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$TypeCase;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings;", "clearDirective", "", "clearType", "hasDirective", "", "add", "addActions", "addAll", "values", "", "addAllActions", "clear", "clearActions", "plusAssign", "plusAssignActions", "plusAssignAllActions", "set", "index", "", "setActions", "ActionsProxy", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final SemanticsOuterClass.Semantics.ActionMappings.Builder _builder;

            public /* synthetic */ Dsl(SemanticsOuterClass.Semantics.ActionMappings.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(SemanticsOuterClass.Semantics.ActionMappings.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: SemanticsKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(SemanticsOuterClass.Semantics.ActionMappings.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ SemanticsOuterClass.Semantics.ActionMappings _build() throws UninitializedMessageException {
                SemanticsOuterClass.Semantics.ActionMappings actionMappingsM9516build = this._builder.m9516build();
                Intrinsics.checkNotNullExpressionValue(actionMappingsM9516build, "_builder.build()");
                return actionMappingsM9516build;
            }

            /* JADX INFO: compiled from: SemanticsKt.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl$ActionsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class ActionsProxy extends DslProxy {
                private ActionsProxy() {
                }
            }

            public final /* synthetic */ DslList getActions() {
                List<SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum> actionsList = this._builder.getActionsList();
                Intrinsics.checkNotNullExpressionValue(actionsList, "_builder.getActionsList()");
                return new DslList(actionsList);
            }

            @JvmName(name = "addActions")
            public final /* synthetic */ void addActions(DslList dslList, SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum value) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.addActions(value);
            }

            @JvmName(name = "plusAssignActions")
            public final /* synthetic */ void plusAssignActions(DslList<SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum, ActionsProxy> dslList, SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum value) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(value, "value");
                addActions(dslList, value);
            }

            @JvmName(name = "addAllActions")
            public final /* synthetic */ void addAllActions(DslList dslList, Iterable values) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(values, "values");
                this._builder.addAllActions(values);
            }

            @JvmName(name = "plusAssignAllActions")
            public final /* synthetic */ void plusAssignAllActions(DslList<SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum, ActionsProxy> dslList, Iterable<? extends SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum> values) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(values, "values");
                addAllActions(dslList, values);
            }

            @JvmName(name = "setActions")
            public final /* synthetic */ void setActions(DslList dslList, int i, SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum value) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setActions(i, value);
            }

            @JvmName(name = "clearActions")
            public final /* synthetic */ void clearActions(DslList dslList) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                this._builder.clearActions();
            }

            @JvmName(name = "getDirective")
            public final SemanticsOuterClass.Semantics.ActionMappings.Directive getDirective() {
                SemanticsOuterClass.Semantics.ActionMappings.Directive directive = this._builder.getDirective();
                Intrinsics.checkNotNullExpressionValue(directive, "_builder.getDirective()");
                return directive;
            }

            @JvmName(name = "setDirective")
            public final void setDirective(SemanticsOuterClass.Semantics.ActionMappings.Directive value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setDirective(value);
            }

            public final void clearDirective() {
                this._builder.clearDirective();
            }

            public final boolean hasDirective() {
                return this._builder.hasDirective();
            }

            @JvmName(name = "getTypeCase")
            public final SemanticsOuterClass.Semantics.ActionMappings.TypeCase getTypeCase() {
                SemanticsOuterClass.Semantics.ActionMappings.TypeCase typeCase = this._builder.getTypeCase();
                Intrinsics.checkNotNullExpressionValue(typeCase, "_builder.getTypeCase()");
                return typeCase;
            }

            public final void clearType() {
                this._builder.clearType();
            }
        }

        private ActionMappingsKt() {
        }

        /* JADX INFO: compiled from: SemanticsKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class DirectiveKt {
            public static final DirectiveKt INSTANCE = new DirectiveKt();

            /* JADX INFO: compiled from: SemanticsKt.kt */
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive$Builder;)V", "value", "", "name", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "Lcom/google/protobuf/ByteString;", "payload", "getPayload", "()Lcom/google/protobuf/ByteString;", "setPayload", "(Lcom/google/protobuf/ByteString;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", "clearName", "", "clearPayload", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Dsl {

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder _builder;

                public /* synthetic */ Dsl(SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                    this(builder);
                }

                private Dsl(SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder builder) {
                    this._builder = builder;
                }

                /* JADX INFO: compiled from: SemanticsKt.kt */
                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    @PublishedApi
                    public final /* synthetic */ Dsl _create(SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        return new Dsl(builder, null);
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                @PublishedApi
                public final /* synthetic */ SemanticsOuterClass.Semantics.ActionMappings.Directive _build() throws UninitializedMessageException {
                    SemanticsOuterClass.Semantics.ActionMappings.Directive directiveM9560build = this._builder.m9560build();
                    Intrinsics.checkNotNullExpressionValue(directiveM9560build, "_builder.build()");
                    return directiveM9560build;
                }

                @JvmName(name = "getName")
                public final String getName() {
                    String name = this._builder.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "_builder.getName()");
                    return name;
                }

                @JvmName(name = "setName")
                public final void setName(String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    this._builder.setName(value);
                }

                public final void clearName() {
                    this._builder.clearName();
                }

                @JvmName(name = "getPayload")
                public final ByteString getPayload() {
                    ByteString payload = this._builder.getPayload();
                    Intrinsics.checkNotNullExpressionValue(payload, "_builder.getPayload()");
                    return payload;
                }

                @JvmName(name = "setPayload")
                public final void setPayload(ByteString value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    this._builder.setPayload(value);
                }

                public final void clearPayload() {
                    this._builder.clearPayload();
                }
            }

            private DirectiveKt() {
            }
        }

        @JvmName(name = "-initializedirective")
        /* JADX INFO: renamed from: -initializedirective, reason: not valid java name */
        public final SemanticsOuterClass.Semantics.ActionMappings.Directive m9493initializedirective(Function1<? super DirectiveKt.Dsl, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            DirectiveKt.Dsl.Companion companion = DirectiveKt.Dsl.INSTANCE;
            SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder builderNewBuilder = SemanticsOuterClass.Semantics.ActionMappings.Directive.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
            DirectiveKt.Dsl dsl_create = companion._create(builderNewBuilder);
            block.invoke(dsl_create);
            return dsl_create._build();
        }
    }

    @JvmName(name = "-initializeactionMappings")
    /* JADX INFO: renamed from: -initializeactionMappings, reason: not valid java name */
    public final SemanticsOuterClass.Semantics.ActionMappings m9491initializeactionMappings(Function1<? super ActionMappingsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ActionMappingsKt.Dsl.Companion companion = ActionMappingsKt.Dsl.INSTANCE;
        SemanticsOuterClass.Semantics.ActionMappings.Builder builderNewBuilder = SemanticsOuterClass.Semantics.ActionMappings.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ActionMappingsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX INFO: compiled from: SemanticsKt.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt;", "", "()V", "range", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializerange", "Dsl", "RangeKt", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class StateMappingsKt {
        public static final StateMappingsKt INSTANCE = new StateMappingsKt();

        /* JADX INFO: compiled from: SemanticsKt.kt */
        @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u0001:\u000234B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001b\u001a\u00020\u001cH\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\"J%\u0010$\u001a\u00020\u001e*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0002\b%J+\u0010&\u001a\u00020\u001e*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0(H\u0007¢\u0006\u0002\b)J\u001d\u0010*\u001a\u00020\u001e*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0002\b+J&\u0010,\u001a\u00020\u001e*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\n¢\u0006\u0002\b-J,\u0010,\u001a\u00020\u001e*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0(H\u0087\n¢\u0006\u0002\b.J.\u0010/\u001a\u00020\u001e*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u00100\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\u0002¢\u0006\u0002\b2R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u00065"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;", "range", "getRange", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;", "setRange", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;)V", "states", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$StatesEnum;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl$StatesProxy;", "getStates", "()Lcom/google/protobuf/kotlin/DslList;", "typeCase", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$TypeCase;", "getTypeCase", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$TypeCase;", "Lcom/google/protobuf/ByteString;", "getValue", "()Lcom/google/protobuf/ByteString;", "setValue", "(Lcom/google/protobuf/ByteString;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings;", "clearRange", "", "clearType", "clearValue", "hasRange", "", "hasValue", "add", "addStates", "addAll", "values", "", "addAllStates", "clear", "clearStates", "plusAssign", "plusAssignStates", "plusAssignAllStates", "set", "index", "", "setStates", "Companion", "StatesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final SemanticsOuterClass.Semantics.StateMappings.Builder _builder;

            public /* synthetic */ Dsl(SemanticsOuterClass.Semantics.StateMappings.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(SemanticsOuterClass.Semantics.StateMappings.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: SemanticsKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(SemanticsOuterClass.Semantics.StateMappings.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ SemanticsOuterClass.Semantics.StateMappings _build() throws UninitializedMessageException {
                SemanticsOuterClass.Semantics.StateMappings stateMappingsM9640build = this._builder.m9640build();
                Intrinsics.checkNotNullExpressionValue(stateMappingsM9640build, "_builder.build()");
                return stateMappingsM9640build;
            }

            /* JADX INFO: compiled from: SemanticsKt.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl$StatesProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class StatesProxy extends DslProxy {
                private StatesProxy() {
                }
            }

            public final /* synthetic */ DslList getStates() {
                List<SemanticsOuterClass.Semantics.StateMappings.StatesEnum> statesList = this._builder.getStatesList();
                Intrinsics.checkNotNullExpressionValue(statesList, "_builder.getStatesList()");
                return new DslList(statesList);
            }

            @JvmName(name = "addStates")
            public final /* synthetic */ void addStates(DslList dslList, SemanticsOuterClass.Semantics.StateMappings.StatesEnum value) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.addStates(value);
            }

            @JvmName(name = "plusAssignStates")
            public final /* synthetic */ void plusAssignStates(DslList<SemanticsOuterClass.Semantics.StateMappings.StatesEnum, StatesProxy> dslList, SemanticsOuterClass.Semantics.StateMappings.StatesEnum value) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(value, "value");
                addStates(dslList, value);
            }

            @JvmName(name = "addAllStates")
            public final /* synthetic */ void addAllStates(DslList dslList, Iterable values) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(values, "values");
                this._builder.addAllStates(values);
            }

            @JvmName(name = "plusAssignAllStates")
            public final /* synthetic */ void plusAssignAllStates(DslList<SemanticsOuterClass.Semantics.StateMappings.StatesEnum, StatesProxy> dslList, Iterable<? extends SemanticsOuterClass.Semantics.StateMappings.StatesEnum> values) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(values, "values");
                addAllStates(dslList, values);
            }

            @JvmName(name = "setStates")
            public final /* synthetic */ void setStates(DslList dslList, int i, SemanticsOuterClass.Semantics.StateMappings.StatesEnum value) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setStates(i, value);
            }

            @JvmName(name = "clearStates")
            public final /* synthetic */ void clearStates(DslList dslList) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                this._builder.clearStates();
            }

            @JvmName(name = "getValue")
            public final ByteString getValue() {
                ByteString value = this._builder.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "_builder.getValue()");
                return value;
            }

            @JvmName(name = "setValue")
            public final void setValue(ByteString value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setValue(value);
            }

            public final void clearValue() {
                this._builder.clearValue();
            }

            public final boolean hasValue() {
                return this._builder.hasValue();
            }

            @JvmName(name = "getRange")
            public final SemanticsOuterClass.Semantics.StateMappings.Range getRange() {
                SemanticsOuterClass.Semantics.StateMappings.Range range = this._builder.getRange();
                Intrinsics.checkNotNullExpressionValue(range, "_builder.getRange()");
                return range;
            }

            @JvmName(name = "setRange")
            public final void setRange(SemanticsOuterClass.Semantics.StateMappings.Range value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setRange(value);
            }

            public final void clearRange() {
                this._builder.clearRange();
            }

            public final boolean hasRange() {
                return this._builder.hasRange();
            }

            @JvmName(name = "getTypeCase")
            public final SemanticsOuterClass.Semantics.StateMappings.TypeCase getTypeCase() {
                SemanticsOuterClass.Semantics.StateMappings.TypeCase typeCase = this._builder.getTypeCase();
                Intrinsics.checkNotNullExpressionValue(typeCase, "_builder.getTypeCase()");
                return typeCase;
            }

            public final void clearType() {
                this._builder.clearType();
            }
        }

        private StateMappingsKt() {
        }

        /* JADX INFO: compiled from: SemanticsKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class RangeKt {
            public static final RangeKt INSTANCE = new RangeKt();

            /* JADX INFO: compiled from: SemanticsKt.kt */
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "maximumValue", "getMaximumValue", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "setMaximumValue", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;)V", "minimumValue", "getMinimumValue", "setMinimumValue", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;", "clearMaximumValue", "", "clearMinimumValue", "hasMaximumValue", "", "hasMinimumValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Dsl {

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final SemanticsOuterClass.Semantics.StateMappings.Range.Builder _builder;

                public /* synthetic */ Dsl(SemanticsOuterClass.Semantics.StateMappings.Range.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                    this(builder);
                }

                private Dsl(SemanticsOuterClass.Semantics.StateMappings.Range.Builder builder) {
                    this._builder = builder;
                }

                /* JADX INFO: compiled from: SemanticsKt.kt */
                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    @PublishedApi
                    public final /* synthetic */ Dsl _create(SemanticsOuterClass.Semantics.StateMappings.Range.Builder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        return new Dsl(builder, null);
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                @PublishedApi
                public final /* synthetic */ SemanticsOuterClass.Semantics.StateMappings.Range _build() throws UninitializedMessageException {
                    SemanticsOuterClass.Semantics.StateMappings.Range rangeM9684build = this._builder.m9684build();
                    Intrinsics.checkNotNullExpressionValue(rangeM9684build, "_builder.build()");
                    return rangeM9684build;
                }

                @JvmName(name = "getMinimumValue")
                public final NumberOuterClass.Number getMinimumValue() {
                    NumberOuterClass.Number minimumValue = this._builder.getMinimumValue();
                    Intrinsics.checkNotNullExpressionValue(minimumValue, "_builder.getMinimumValue()");
                    return minimumValue;
                }

                @JvmName(name = "setMinimumValue")
                public final void setMinimumValue(NumberOuterClass.Number value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    this._builder.setMinimumValue(value);
                }

                public final void clearMinimumValue() {
                    this._builder.clearMinimumValue();
                }

                public final boolean hasMinimumValue() {
                    return this._builder.hasMinimumValue();
                }

                @JvmName(name = "getMaximumValue")
                public final NumberOuterClass.Number getMaximumValue() {
                    NumberOuterClass.Number maximumValue = this._builder.getMaximumValue();
                    Intrinsics.checkNotNullExpressionValue(maximumValue, "_builder.getMaximumValue()");
                    return maximumValue;
                }

                @JvmName(name = "setMaximumValue")
                public final void setMaximumValue(NumberOuterClass.Number value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    this._builder.setMaximumValue(value);
                }

                public final void clearMaximumValue() {
                    this._builder.clearMaximumValue();
                }

                public final boolean hasMaximumValue() {
                    return this._builder.hasMaximumValue();
                }
            }

            private RangeKt() {
            }
        }

        @JvmName(name = "-initializerange")
        /* JADX INFO: renamed from: -initializerange, reason: not valid java name */
        public final SemanticsOuterClass.Semantics.StateMappings.Range m9494initializerange(Function1<? super RangeKt.Dsl, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            RangeKt.Dsl.Companion companion = RangeKt.Dsl.INSTANCE;
            SemanticsOuterClass.Semantics.StateMappings.Range.Builder builderNewBuilder = SemanticsOuterClass.Semantics.StateMappings.Range.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
            RangeKt.Dsl dsl_create = companion._create(builderNewBuilder);
            block.invoke(dsl_create);
            return dsl_create._build();
        }
    }

    @JvmName(name = "-initializestateMappings")
    /* JADX INFO: renamed from: -initializestateMappings, reason: not valid java name */
    public final SemanticsOuterClass.Semantics.StateMappings m9492initializestateMappings(Function1<? super StateMappingsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        StateMappingsKt.Dsl.Companion companion = StateMappingsKt.Dsl.INSTANCE;
        SemanticsOuterClass.Semantics.StateMappings.Builder builderNewBuilder = SemanticsOuterClass.Semantics.StateMappings.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        StateMappingsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}

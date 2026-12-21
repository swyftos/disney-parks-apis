package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass;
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

/* JADX INFO: compiled from: ChangeReportKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt;", "", "()V", "change", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializechange", "ChangeKt", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ChangeReportKt {
    public static final ChangeReportKt INSTANCE = new ChangeReportKt();

    /* JADX INFO: compiled from: ChangeReportKt.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change;", "change", "getChange", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change;", "setChange", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport;", "clearChange", "", "hasChange", "", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Alexa.ChangeReport.Builder _builder;

        public /* synthetic */ Dsl(Alexa.ChangeReport.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Alexa.ChangeReport.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: ChangeReportKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Alexa.ChangeReport.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Alexa.ChangeReport _build() throws UninitializedMessageException {
            Alexa.ChangeReport changeReportM5940build = this._builder.m5940build();
            Intrinsics.checkNotNullExpressionValue(changeReportM5940build, "_builder.build()");
            return changeReportM5940build;
        }

        @JvmName(name = "getChange")
        public final Alexa.ChangeReport.Change getChange() {
            Alexa.ChangeReport.Change change = this._builder.getChange();
            Intrinsics.checkNotNullExpressionValue(change, "_builder.getChange()");
            return change;
        }

        @JvmName(name = "setChange")
        public final void setChange(Alexa.ChangeReport.Change value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setChange(value);
        }

        public final void clearChange() {
            this._builder.clearChange();
        }

        public final boolean hasChange() {
            return this._builder.hasChange();
        }
    }

    private ChangeReportKt() {
    }

    /* JADX INFO: compiled from: ChangeReportKt.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt;", "", "()V", "cause", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$CauseKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializecause", "CauseKt", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ChangeKt {
        public static final ChangeKt INSTANCE = new ChangeKt();

        /* JADX INFO: compiled from: ChangeReportKt.kt */
        @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002'(B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J%\u0010\u0018\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0002\b\u0019J+\u0010\u001a\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0007¢\u0006\u0002\b\u001dJ\u001d\u0010\u001e\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0002\b\u001fJ&\u0010 \u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\n¢\u0006\u0002\b!J,\u0010 \u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0087\n¢\u0006\u0002\b\"J.\u0010#\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\u0002¢\u0006\u0002\b&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause;", "cause", "getCause", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause;", "setCause", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause;)V", "properties", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$Property;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$Dsl$PropertiesProxy;", "getProperties", "()Lcom/google/protobuf/kotlin/DslList;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change;", "clearCause", "", "hasCause", "", "add", "addProperties", "addAll", "values", "", "addAllProperties", "clear", "clearProperties", "plusAssign", "plusAssignProperties", "plusAssignAllProperties", "set", "index", "", "setProperties", "Companion", "PropertiesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Alexa.ChangeReport.Change.Builder _builder;

            public /* synthetic */ Dsl(Alexa.ChangeReport.Change.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(Alexa.ChangeReport.Change.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: ChangeReportKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(Alexa.ChangeReport.Change.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ Alexa.ChangeReport.Change _build() throws UninitializedMessageException {
                Alexa.ChangeReport.Change changeM5984build = this._builder.m5984build();
                Intrinsics.checkNotNullExpressionValue(changeM5984build, "_builder.build()");
                return changeM5984build;
            }

            @JvmName(name = "getCause")
            public final Alexa.ChangeReport.Change.Cause getCause() {
                Alexa.ChangeReport.Change.Cause cause = this._builder.getCause();
                Intrinsics.checkNotNullExpressionValue(cause, "_builder.getCause()");
                return cause;
            }

            @JvmName(name = "setCause")
            public final void setCause(Alexa.ChangeReport.Change.Cause value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setCause(value);
            }

            public final void clearCause() {
                this._builder.clearCause();
            }

            public final boolean hasCause() {
                return this._builder.hasCause();
            }

            /* JADX INFO: compiled from: ChangeReportKt.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$Dsl$PropertiesProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class PropertiesProxy extends DslProxy {
                private PropertiesProxy() {
                }
            }

            public final /* synthetic */ DslList getProperties() {
                List<PropertyOuterClass.Property> propertiesList = this._builder.getPropertiesList();
                Intrinsics.checkNotNullExpressionValue(propertiesList, "_builder.getPropertiesList()");
                return new DslList(propertiesList);
            }

            @JvmName(name = "addProperties")
            public final /* synthetic */ void addProperties(DslList dslList, PropertyOuterClass.Property value) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.addProperties(value);
            }

            @JvmName(name = "plusAssignProperties")
            public final /* synthetic */ void plusAssignProperties(DslList<PropertyOuterClass.Property, PropertiesProxy> dslList, PropertyOuterClass.Property value) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(value, "value");
                addProperties(dslList, value);
            }

            @JvmName(name = "addAllProperties")
            public final /* synthetic */ void addAllProperties(DslList dslList, Iterable values) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(values, "values");
                this._builder.addAllProperties(values);
            }

            @JvmName(name = "plusAssignAllProperties")
            public final /* synthetic */ void plusAssignAllProperties(DslList<PropertyOuterClass.Property, PropertiesProxy> dslList, Iterable<PropertyOuterClass.Property> values) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(values, "values");
                addAllProperties(dslList, values);
            }

            @JvmName(name = "setProperties")
            public final /* synthetic */ void setProperties(DslList dslList, int i, PropertyOuterClass.Property value) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setProperties(i, value);
            }

            @JvmName(name = "clearProperties")
            public final /* synthetic */ void clearProperties(DslList dslList) {
                Intrinsics.checkNotNullParameter(dslList, "<this>");
                this._builder.clearProperties();
            }
        }

        private ChangeKt() {
        }

        /* JADX INFO: compiled from: ChangeReportKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$CauseKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class CauseKt {
            public static final CauseKt INSTANCE = new CauseKt();

            /* JADX INFO: compiled from: ChangeReportKt.kt */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0001J\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$CauseKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause$Type;", "type", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause$Type;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause$Type;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause;", "clearType", "", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Dsl {

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final Alexa.ChangeReport.Change.Cause.Builder _builder;

                public /* synthetic */ Dsl(Alexa.ChangeReport.Change.Cause.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                    this(builder);
                }

                private Dsl(Alexa.ChangeReport.Change.Cause.Builder builder) {
                    this._builder = builder;
                }

                /* JADX INFO: compiled from: ChangeReportKt.kt */
                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$CauseKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$CauseKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    @PublishedApi
                    public final /* synthetic */ Dsl _create(Alexa.ChangeReport.Change.Cause.Builder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        return new Dsl(builder, null);
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                @PublishedApi
                public final /* synthetic */ Alexa.ChangeReport.Change.Cause _build() throws UninitializedMessageException {
                    Alexa.ChangeReport.Change.Cause causeM6028build = this._builder.m6028build();
                    Intrinsics.checkNotNullExpressionValue(causeM6028build, "_builder.build()");
                    return causeM6028build;
                }

                @JvmName(name = "getType")
                public final Alexa.ChangeReport.Change.Cause.Type getType() {
                    Alexa.ChangeReport.Change.Cause.Type type = this._builder.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "_builder.getType()");
                    return type;
                }

                @JvmName(name = "setType")
                public final void setType(Alexa.ChangeReport.Change.Cause.Type value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    this._builder.setType(value);
                }

                public final void clearType() {
                    this._builder.clearType();
                }
            }

            private CauseKt() {
            }
        }

        @JvmName(name = "-initializecause")
        /* JADX INFO: renamed from: -initializecause, reason: not valid java name */
        public final Alexa.ChangeReport.Change.Cause m8893initializecause(Function1<? super CauseKt.Dsl, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            CauseKt.Dsl.Companion companion = CauseKt.Dsl.INSTANCE;
            Alexa.ChangeReport.Change.Cause.Builder builderNewBuilder = Alexa.ChangeReport.Change.Cause.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
            CauseKt.Dsl dsl_create = companion._create(builderNewBuilder);
            block.invoke(dsl_create);
            return dsl_create._build();
        }
    }

    @JvmName(name = "-initializechange")
    /* JADX INFO: renamed from: -initializechange, reason: not valid java name */
    public final Alexa.ChangeReport.Change m8892initializechange(Function1<? super ChangeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ChangeKt.Dsl.Companion companion = ChangeKt.Dsl.INSTANCE;
        Alexa.ChangeReport.Change.Builder builderNewBuilder = Alexa.ChangeReport.Change.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ChangeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}

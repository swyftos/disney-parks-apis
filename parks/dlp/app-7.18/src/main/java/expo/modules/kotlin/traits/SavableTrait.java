package expo.modules.kotlin.traits;

import android.graphics.Bitmap;
import com.urbanairship.json.matchers.ExactValueMatcher;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.UtilsKt;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.objects.ObjectDefinitionBuilder;
import expo.modules.kotlin.objects.ObjectDefinitionData;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.TypeConverterProvider;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \r*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\rB\u001d\b\u0001\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0005H\u0016R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lexpo/modules/kotlin/traits/SavableTrait;", "InputType", "Lexpo/modules/kotlin/traits/Trait;", "exportImpl", "Lkotlin/Function1;", "Lexpo/modules/kotlin/AppContext;", "Lexpo/modules/kotlin/objects/ObjectDefinitionData;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getExportImpl", "()Lkotlin/jvm/functions/Function1;", "export", "appContext", "Companion", "expo-modules-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SavableTrait<InputType> implements Trait<InputType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Function1 exportImpl;

    @PublishedApi
    public SavableTrait(@NotNull Function1<? super AppContext, ObjectDefinitionData> exportImpl) {
        Intrinsics.checkNotNullParameter(exportImpl, "exportImpl");
        this.exportImpl = exportImpl;
    }

    @NotNull
    public final Function1<AppContext, ObjectDefinitionData> getExportImpl() {
        return this.exportImpl;
    }

    @Override // expo.modules.kotlin.traits.Trait
    @NotNull
    public ObjectDefinitionData export(@NotNull AppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return (ObjectDefinitionData) this.exportImpl.invoke(appContext);
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0004\u001a\u00020\u0005\"\u0006\b\u0001\u0010\u0006\u0018\u0001\"\u0006\b\u0002\u0010\u0007\u0018\u00012\u0006\u0010\b\u001a\u00020\t2M\b\u0004\u0010\n\u001aG\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u0011H\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u0011H\u0007¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bH\u0081\bø\u0001\u0000J1\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0014\"\u0010\b\u0001\u0010\u0015\u0018\u0001*\b\u0012\u0004\u0012\u00020\u00170\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0019H\u0086\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001b"}, d2 = {"Lexpo/modules/kotlin/traits/SavableTrait$Companion;", "", "<init>", "()V", "createImplementation", "Lexpo/modules/kotlin/objects/ObjectDefinitionData;", "InputType", "OptionType", "appContext", "Lexpo/modules/kotlin/AppContext;", "saveToFile", "Lkotlin/Function3;", "Ljava/io/File;", "Lkotlin/ParameterName;", "name", "file", "input", "options", "", "create", "Lexpo/modules/kotlin/traits/SavableTrait;", "T", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Landroid/graphics/Bitmap;", "klass", "Lkotlin/reflect/KClass;", "SavableBitmapOptions", "expo-modules-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSavableTrait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavableTrait.kt\nexpo/modules/kotlin/traits/SavableTrait$Companion\n+ 2 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilder\n+ 3 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeKt\n+ 4 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeProvider\n+ 5 UntypedAsyncFunctionComponent.kt\nexpo/modules/kotlin/functions/UntypedAsyncFunctionComponentKt\n+ 6 EnforceType.kt\nexpo/modules/kotlin/types/EnforceTypeKt\n*L\n1#1,58:1\n259#2:59\n262#2,3:115\n181#3,8:60\n168#3:68\n158#3,8:71\n189#3:79\n168#3:80\n158#3,8:81\n143#4,2:69\n13#5,6:89\n19#5,19:96\n11#6:95\n*S KotlinDebug\n*F\n+ 1 SavableTrait.kt\nexpo/modules/kotlin/traits/SavableTrait$Companion\n*L\n33#1:59\n33#1:115,3\n33#1:60,8\n33#1:68\n33#1:71,8\n33#1:79\n33#1:80\n33#1:81,8\n33#1:69,2\n33#1:89,6\n33#1:96,19\n33#1:95\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;", "Lexpo/modules/kotlin/records/Record;", "compression", "", "<init>", "(I)V", "getCompression", "()I", "component1", "copy", ExactValueMatcher.EQUALS_VALUE_KEY, "", "other", "", "hashCode", "toString", "", "expo-modules-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class SavableBitmapOptions implements Record {
            private final int compression;

            public SavableBitmapOptions() {
                this(0, 1, null);
            }

            public static /* synthetic */ SavableBitmapOptions copy$default(SavableBitmapOptions savableBitmapOptions, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = savableBitmapOptions.compression;
                }
                return savableBitmapOptions.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCompression() {
                return this.compression;
            }

            @NotNull
            public final SavableBitmapOptions copy(int compression) {
                return new SavableBitmapOptions(compression);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SavableBitmapOptions) && this.compression == ((SavableBitmapOptions) other).compression;
            }

            public int hashCode() {
                return Integer.hashCode(this.compression);
            }

            @NotNull
            public String toString() {
                return "SavableBitmapOptions(compression=" + this.compression + ")";
            }

            public SavableBitmapOptions(int i) {
                this.compression = i;
            }

            public /* synthetic */ SavableBitmapOptions(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? 100 : i);
            }

            public final int getCompression() {
                return this.compression;
            }
        }

        private Companion() {
        }

        @PublishedApi
        public final /* synthetic */ <InputType, OptionType> ObjectDefinitionData createImplementation(AppContext appContext, final Function3<? super File, ? super InputType, ? super OptionType, Unit> saveToFile) {
            AsyncFunctionComponent stringAsyncFunctionComponent;
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(saveToFile, "saveToFile");
            final WeakReference weakReferenceWeak = UtilsKt.weak(appContext);
            ObjectDefinitionBuilder objectDefinitionBuilder = new ObjectDefinitionBuilder(null, 1, null);
            TypeConverterProvider converters = objectDefinitionBuilder.getConverters();
            Intrinsics.reifiedOperationMarker(4, "InputType");
            Intrinsics.reifiedOperationMarker(4, "OptionType");
            AnyTypeProvider anyTypeProvider = AnyTypeProvider.INSTANCE;
            Intrinsics.reifiedOperationMarker(4, "InputType");
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            Intrinsics.reifiedOperationMarker(3, "InputType");
            AnyType anyType = anyTypeProvider.getTypesMap().get(new Pair(orCreateKotlinClass, false));
            if (anyType == null) {
                Intrinsics.needClassReification();
                Intrinsics.needClassReification();
                SavableTrait$Companion$createImplementation$$inlined$apply$lambda$1 savableTrait$Companion$createImplementation$$inlined$apply$lambda$1 = new Function0<KType>() { // from class: expo.modules.kotlin.traits.SavableTrait$Companion$createImplementation$$inlined$apply$lambda$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "InputType");
                        return null;
                    }
                };
                Intrinsics.reifiedOperationMarker(4, "InputType");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(3, "InputType");
                anyType = new AnyType(new LazyKType(orCreateKotlinClass2, false, savableTrait$Companion$createImplementation$$inlined$apply$lambda$1), converters);
            }
            Intrinsics.reifiedOperationMarker(4, "OptionType");
            KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
            Intrinsics.reifiedOperationMarker(3, "OptionType");
            AnyType anyType2 = anyTypeProvider.getTypesMap().get(new Pair(orCreateKotlinClass3, false));
            if (anyType2 == null) {
                Intrinsics.needClassReification();
                Intrinsics.needClassReification();
                SavableTrait$Companion$createImplementation$$inlined$apply$lambda$2 savableTrait$Companion$createImplementation$$inlined$apply$lambda$2 = new Function0<KType>() { // from class: expo.modules.kotlin.traits.SavableTrait$Companion$createImplementation$$inlined$apply$lambda$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "OptionType");
                        return null;
                    }
                };
                Intrinsics.reifiedOperationMarker(4, "OptionType");
                KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(3, "OptionType");
                anyType2 = new AnyType(new LazyKType(orCreateKotlinClass4, false, savableTrait$Companion$createImplementation$$inlined$apply$lambda$2), converters);
            }
            AnyType[] anyTypeArr = {anyType, anyType2};
            Intrinsics.needClassReification();
            Function1<Object[], Unit> function1 = new Function1<Object[], Unit>() { // from class: expo.modules.kotlin.traits.SavableTrait$Companion$createImplementation$lambda$1$$inlined$AsyncFunction$3
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws IOException, Exceptions.AppContextLost {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    AppContext appContext2 = (AppContext) weakReferenceWeak.get();
                    if (appContext2 == null) {
                        throw new Exceptions.AppContextLost();
                    }
                    File file = new File(appContext2.getCacheDirectory(), UUID.randomUUID().toString());
                    file.createNewFile();
                    saveToFile.invoke(file, obj, obj2);
                    return Unit.INSTANCE;
                }
            };
            if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                stringAsyncFunctionComponent = new IntAsyncFunctionComponent("saveAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent = new BoolAsyncFunctionComponent("saveAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent("saveAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                stringAsyncFunctionComponent = new FloatAsyncFunctionComponent("saveAsync", anyTypeArr, function1);
            } else {
                stringAsyncFunctionComponent = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("saveAsync", anyTypeArr, function1) : new UntypedAsyncFunctionComponent("saveAsync", anyTypeArr, function1);
            }
            objectDefinitionBuilder.getAsyncFunctions().put("saveAsync", stringAsyncFunctionComponent);
            return objectDefinitionBuilder.buildObject();
        }

        public static /* synthetic */ SavableTrait create$default(Companion companion, KClass klass, int i, Object obj) {
            if ((i & 1) != 0) {
                Intrinsics.reifiedOperationMarker(4, "T");
                klass = Reflection.getOrCreateKotlinClass(SharedRef.class);
            }
            Intrinsics.checkNotNullParameter(klass, "klass");
            Intrinsics.needClassReification();
            return new SavableTrait(SavableTrait$Companion$create$1.INSTANCE);
        }

        public final /* synthetic */ <T extends SharedRef<Bitmap>> SavableTrait<T> create(KClass<T> klass) {
            Intrinsics.checkNotNullParameter(klass, "klass");
            Intrinsics.needClassReification();
            return new SavableTrait<>(SavableTrait$Companion$create$1.INSTANCE);
        }
    }
}

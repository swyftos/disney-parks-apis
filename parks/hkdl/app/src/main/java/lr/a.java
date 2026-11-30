package lr;

import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 '2\u00020\u0001:\u0003\u0013\u000e\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0018\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u001a\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010#\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R\u0017\u0010%\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 ¨\u0006("}, d2 = {"Llr/a;", "", "Llr/a$b;", "builder", "<init>", "(Llr/a$b;)V", "Llr/a$a;", "countryCode", "Llr/a$a;", "e", "()Llr/a$a;", "", "addressLineOneLimit", "I", "a", "()I", "addressLineTwoLimit", "c", "addressLineThreeLimit", "b", "cityLimit", "d", "stateProvidenceCountyLimit", "g", "zipCodeLength", "h", "phoneLimit", "f", "", "isStateOrTerritoryFieldVisible", "Z", "l", "()Z", "isCountyFieldVisible", "i", "isProvincePickerFieldVisible", "j", "isStateFieldVisible", "k", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int addressLineOneLimit;
    private final int addressLineThreeLimit;
    private final int addressLineTwoLimit;
    private final int cityLimit;
    private final EnumC0098a countryCode;
    private final boolean isCountyFieldVisible;
    private final boolean isProvincePickerFieldVisible;
    private final boolean isStateFieldVisible;
    private final boolean isStateOrTerritoryFieldVisible;
    private final int phoneLimit;
    private final int stateProvidenceCountyLimit;
    private final int zipCodeLength;

    /* JADX INFO: renamed from: lr.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Llr/a$a;", "", "", "countryCode", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "US", "CA", "GB", "UK", "REST_OF_WORLD", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0098a {
        US("US"),
        CA("CA"),
        GB("GB"),
        UK("UK"),
        REST_OF_WORLD("");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String countryCode;

        EnumC0098a(String str) {
            this.countryCode = str;
        }

        public static EnumEntries<EnumC0098a> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.countryCode;
        }
    }

    /* JADX INFO: renamed from: lr.a$c, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0012"}, d2 = {"Llr/a$c;", "", "<init>", "()V", "Llr/a$b;", "d", "()Llr/a$b;", "getUSConfigBuilder$annotations", "USConfigBuilder", "a", "getCAConfigBuilder$annotations", "CAConfigBuilder", "c", "getUKConfigBuilder$annotations", "UKConfigBuilder", "b", "getRestOfTheWorldConfigBuilder$annotations", "RestOfTheWorldConfigBuilder", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Builder a() {
            return new Builder(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 16383, null).n(EnumC0098a.CA).q(10).p(10).u(8).r(true);
        }

        public final Builder b() {
            return new Builder(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 16383, null).n(EnumC0098a.REST_OF_WORLD).q(5).p(15).u(10).t(true);
        }

        public final Builder c() {
            return new Builder(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 16383, null).n(EnumC0098a.GB).q(5).p(15).u(10).o(true);
        }

        public final Builder d() {
            return new Builder(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 16383, null).s(true);
        }

        private Companion() {
        }
    }

    public /* synthetic */ a(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getAddressLineOneLimit() {
        return this.addressLineOneLimit;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getAddressLineThreeLimit() {
        return this.addressLineThreeLimit;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getAddressLineTwoLimit() {
        return this.addressLineTwoLimit;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getCityLimit() {
        return this.cityLimit;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final EnumC0098a getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getPhoneLimit() {
        return this.phoneLimit;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getStateProvidenceCountyLimit() {
        return this.stateProvidenceCountyLimit;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getZipCodeLength() {
        return this.zipCodeLength;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsCountyFieldVisible() {
        return this.isCountyFieldVisible;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsProvincePickerFieldVisible() {
        return this.isProvincePickerFieldVisible;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsStateFieldVisible() {
        return this.isStateFieldVisible;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsStateOrTerritoryFieldVisible() {
        return this.isStateOrTerritoryFieldVisible;
    }

    private a(Builder builder) {
        this.countryCode = builder.getCountryCode();
        this.addressLineOneLimit = builder.getAddressLineOneLimit();
        this.addressLineTwoLimit = builder.getAddressLineTwoLimit();
        this.addressLineThreeLimit = builder.getAddressLineThreeLimit();
        this.cityLimit = builder.getCityLimit();
        this.stateProvidenceCountyLimit = builder.getStateProvidenceCountyLimit();
        this.zipCodeLength = builder.getZipCodeLength();
        this.phoneLimit = builder.getPhoneLimit();
        this.isStateOrTerritoryFieldVisible = builder.getStateOrTerritoryFieldVisible();
        this.isCountyFieldVisible = builder.getCountyFieldVisible();
        this.isProvincePickerFieldVisible = builder.getProvincePickerFieldVisible();
        this.isStateFieldVisible = builder.getStateFieldVisible();
    }

    /* JADX INFO: renamed from: lr.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b,\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0019J\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0019J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010(\"\u0004\b3\u00104R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00101\u001a\u0004\b5\u0010(\"\u0004\b6\u00104R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00101\u001a\u0004\b7\u0010(\"\u0004\b8\u00104R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00101\u001a\u0004\b9\u0010(\"\u0004\b:\u00104R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00101\u001a\u0004\b;\u0010(\"\u0004\b<\u00104R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00101\u001a\u0004\b=\u0010(\"\u0004\b>\u00104R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00101\u001a\u0004\b?\u0010(\"\u0004\b@\u00104R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00101\u001a\u0004\bA\u0010(\"\u0004\bB\u00104R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00101\u001a\u0004\bC\u0010(\"\u0004\bD\u00104R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010E\u001a\u0004\bJ\u0010G\"\u0004\bK\u0010IR\"\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010E\u001a\u0004\bL\u0010G\"\u0004\bM\u0010IR\"\u0010\u0012\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010E\u001a\u0004\bN\u0010G\"\u0004\bO\u0010I¨\u0006P"}, d2 = {"Llr/a$b;", "", "Llr/a$a;", "countryCode", "", "addressLineOneLimit", "addressLineTwoLimit", "addressLineThreeLimit", "cityLimit", "stateProvidenceCountyLimit", "zipCodeLength", "phoneLimit", "phoneMinCharacters", "phoneMaxCharacters", "", "stateOrTerritoryFieldVisible", "countyFieldVisible", "provincePickerFieldVisible", "stateFieldVisible", "<init>", "(Llr/a$a;IIIIIIIIIZZZZ)V", "addressCountry", "n", "(Llr/a$a;)Llr/a$b;", "u", "(I)Llr/a$b;", "t", "(Z)Llr/a$b;", "o", "r", "s", "q", "p", "Llr/a;", "a", "()Llr/a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Llr/a$a;", "f", "()Llr/a$a;", "setCountryCode", "(Llr/a$a;)V", "I", "b", "setAddressLineOneLimit", "(I)V", "d", "setAddressLineTwoLimit", "c", "setAddressLineThreeLimit", "e", "setCityLimit", "l", "setStateProvidenceCountyLimit", "m", "setZipCodeLength", "h", "setPhoneLimit", "getPhoneMinCharacters", "setPhoneMinCharacters", "getPhoneMaxCharacters", "setPhoneMaxCharacters", "Z", "k", "()Z", "setStateOrTerritoryFieldVisible", "(Z)V", "g", "setCountyFieldVisible", "i", "setProvincePickerFieldVisible", "j", "setStateFieldVisible", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddressCountryConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressCountryConfig.kt\ncom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
    public static final /* data */ class Builder {
        private int addressLineOneLimit;
        private int addressLineThreeLimit;
        private int addressLineTwoLimit;
        private int cityLimit;
        private EnumC0098a countryCode;
        private boolean countyFieldVisible;
        private int phoneLimit;
        private int phoneMaxCharacters;
        private int phoneMinCharacters;
        private boolean provincePickerFieldVisible;
        private boolean stateFieldVisible;
        private boolean stateOrTerritoryFieldVisible;
        private int stateProvidenceCountyLimit;
        private int zipCodeLength;

        public Builder(EnumC0098a enumC0098a, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2, boolean z3, boolean z4) {
            Intrinsics.checkNotNullParameter(enumC0098a, "countryCode");
            this.countryCode = enumC0098a;
            this.addressLineOneLimit = i;
            this.addressLineTwoLimit = i2;
            this.addressLineThreeLimit = i3;
            this.cityLimit = i4;
            this.stateProvidenceCountyLimit = i5;
            this.zipCodeLength = i6;
            this.phoneLimit = i7;
            this.phoneMinCharacters = i8;
            this.phoneMaxCharacters = i9;
            this.stateOrTerritoryFieldVisible = z;
            this.countyFieldVisible = z2;
            this.provincePickerFieldVisible = z3;
            this.stateFieldVisible = z4;
        }

        public final a a() {
            return new a(this, null);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getAddressLineOneLimit() {
            return this.addressLineOneLimit;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getAddressLineThreeLimit() {
            return this.addressLineThreeLimit;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getAddressLineTwoLimit() {
            return this.addressLineTwoLimit;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getCityLimit() {
            return this.cityLimit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return this.countryCode == builder.countryCode && this.addressLineOneLimit == builder.addressLineOneLimit && this.addressLineTwoLimit == builder.addressLineTwoLimit && this.addressLineThreeLimit == builder.addressLineThreeLimit && this.cityLimit == builder.cityLimit && this.stateProvidenceCountyLimit == builder.stateProvidenceCountyLimit && this.zipCodeLength == builder.zipCodeLength && this.phoneLimit == builder.phoneLimit && this.phoneMinCharacters == builder.phoneMinCharacters && this.phoneMaxCharacters == builder.phoneMaxCharacters && this.stateOrTerritoryFieldVisible == builder.stateOrTerritoryFieldVisible && this.countyFieldVisible == builder.countyFieldVisible && this.provincePickerFieldVisible == builder.provincePickerFieldVisible && this.stateFieldVisible == builder.stateFieldVisible;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final EnumC0098a getCountryCode() {
            return this.countryCode;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getCountyFieldVisible() {
            return this.countyFieldVisible;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getPhoneLimit() {
            return this.phoneLimit;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((this.countryCode.hashCode() * 31) + Integer.hashCode(this.addressLineOneLimit)) * 31) + Integer.hashCode(this.addressLineTwoLimit)) * 31) + Integer.hashCode(this.addressLineThreeLimit)) * 31) + Integer.hashCode(this.cityLimit)) * 31) + Integer.hashCode(this.stateProvidenceCountyLimit)) * 31) + Integer.hashCode(this.zipCodeLength)) * 31) + Integer.hashCode(this.phoneLimit)) * 31) + Integer.hashCode(this.phoneMinCharacters)) * 31) + Integer.hashCode(this.phoneMaxCharacters)) * 31) + Boolean.hashCode(this.stateOrTerritoryFieldVisible)) * 31) + Boolean.hashCode(this.countyFieldVisible)) * 31) + Boolean.hashCode(this.provincePickerFieldVisible)) * 31) + Boolean.hashCode(this.stateFieldVisible);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getProvincePickerFieldVisible() {
            return this.provincePickerFieldVisible;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getStateFieldVisible() {
            return this.stateFieldVisible;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getStateOrTerritoryFieldVisible() {
            return this.stateOrTerritoryFieldVisible;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getStateProvidenceCountyLimit() {
            return this.stateProvidenceCountyLimit;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final int getZipCodeLength() {
            return this.zipCodeLength;
        }

        public final Builder n(EnumC0098a addressCountry) {
            Intrinsics.checkNotNullParameter(addressCountry, "addressCountry");
            this.countryCode = addressCountry;
            return this;
        }

        public final Builder o(boolean countyFieldVisible) {
            this.countyFieldVisible = countyFieldVisible;
            return this;
        }

        public final Builder p(int phoneMaxCharacters) {
            this.phoneMaxCharacters = phoneMaxCharacters;
            return this;
        }

        public final Builder q(int phoneMinCharacters) {
            this.phoneMinCharacters = phoneMinCharacters;
            return this;
        }

        public final Builder r(boolean provincePickerFieldVisible) {
            this.provincePickerFieldVisible = provincePickerFieldVisible;
            return this;
        }

        public final Builder s(boolean stateFieldVisible) {
            this.stateFieldVisible = stateFieldVisible;
            return this;
        }

        public final Builder t(boolean stateOrTerritoryFieldVisible) {
            this.stateOrTerritoryFieldVisible = stateOrTerritoryFieldVisible;
            return this;
        }

        public String toString() {
            return "Builder(countryCode=" + this.countryCode + ", addressLineOneLimit=" + this.addressLineOneLimit + ", addressLineTwoLimit=" + this.addressLineTwoLimit + ", addressLineThreeLimit=" + this.addressLineThreeLimit + ", cityLimit=" + this.cityLimit + ", stateProvidenceCountyLimit=" + this.stateProvidenceCountyLimit + ", zipCodeLength=" + this.zipCodeLength + ", phoneLimit=" + this.phoneLimit + ", phoneMinCharacters=" + this.phoneMinCharacters + ", phoneMaxCharacters=" + this.phoneMaxCharacters + ", stateOrTerritoryFieldVisible=" + this.stateOrTerritoryFieldVisible + ", countyFieldVisible=" + this.countyFieldVisible + ", provincePickerFieldVisible=" + this.provincePickerFieldVisible + ", stateFieldVisible=" + this.stateFieldVisible + ")";
        }

        public final Builder u(int zipCodeLength) {
            this.zipCodeLength = zipCodeLength;
            return this;
        }

        public /* synthetic */ Builder(EnumC0098a enumC0098a, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2, boolean z3, boolean z4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? EnumC0098a.US : enumC0098a, (i10 & 2) != 0 ? 30 : i, (i10 & 4) != 0 ? 30 : i2, (i10 & 8) == 0 ? i3 : 30, (i10 & 16) != 0 ? 28 : i4, (i10 & 32) == 0 ? i5 : 28, (i10 & 64) != 0 ? 5 : i6, (i10 & Barcode.ITF) != 0 ? 25 : i7, (i10 & 256) != 0 ? 10 : i8, (i10 & Barcode.UPC_A) == 0 ? i9 : 10, (i10 & Barcode.UPC_E) != 0 ? false : z, (i10 & Barcode.PDF417) != 0 ? false : z2, (i10 & Barcode.AZTEC) != 0 ? false : z3, (i10 & 8192) != 0 ? false : z4);
        }
    }
}

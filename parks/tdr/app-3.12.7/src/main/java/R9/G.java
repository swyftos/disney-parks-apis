package R9;

import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: PhotoAddressInputErrorType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"LR9/G;", "", "", "messageRes", "<init>", "(Ljava/lang/String;II)V", "a", "I", "b", "()I", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum G {
    LAST_NAME_INPUT(R$string.label_photo_address_error_last_name_input),
    LAST_NAME_MIXTURE_OF_FULL_AND_HALF(R$string.label_photo_address_error_last_name_mixture_full_and_half),
    LAST_NAME_CHARACTER_LIMIT(R$string.label_photo_address_error_last_name_character_limit),
    FIRST_NAME_INPUT(R$string.label_photo_address_error_first_name_input),
    FIRST_NAME_MIXTURE_OF_FULL_AND_HALF(R$string.label_photo_address_error_first_name_mixture_full_and_half),
    FIRST_NAME_CHARACTER_LIMIT(R$string.label_photo_address_error_first_name_character_limit),
    NAME_KANA_INPUT(R$string.label_photo_address_error_name_kana_input),
    NAME_KANA_CHARACTER_LIMIT(R$string.label_photo_address_error_name_kana_character_limit),
    NAME_KANA_CONTAIN_EXCEPT_DOUBLE_BYTE_KANA_CHARACTER(R$string.label_photo_address_error_name_kana_contain_prohibited_character),
    POSTAL_CODE_INPUT(R$string.label_photo_address_error_postal_code_input),
    POSTAL_CODE_CHARACTER_COUNT(R$string.label_photo_address_error_postal_code_character_count),
    POSTAL_CODE_CONTAIN_EXCEPT_SINGLE_BYTE_NUM_CHARACTER(R$string.label_photo_address_error_postal_code_contain_prohibited_character),
    CITY_INPUT(R$string.label_photo_address_error_city_input),
    CITY_CHARACTER_LIMIT(R$string.label_photo_address_error_city_character_limit),
    CITY_CONTAIN_SINGLE_BYTE_COLON_CHARACTER(R$string.label_photo_address_error_city_contain_prohibited_character),
    ADDRESS_AND_BUILDING_NAME_INPUT(R$string.label_photo_address_error_address_and_building_input),
    ADDRESS_AND_BUILDING_NAME_CHARACTER_LIMIT(R$string.label_photo_address_error_address_and_building_character_limit),
    ADDRESS_AND_BUILDING_NAME_CONTAIN_SINGLE_BYTE_COLON_CHARACTER(R$string.label_photo_address_error_address_and_building_contain_prohibited_character),
    PHONE_NUMBER_INPUT(R$string.label_photo_address_error_phone_number_input),
    PHONE_NUMBER_CHARACTER_LIMIT(R$string.label_photo_address_error_phone_number_character_limit),
    PHONE_NUMBER_CONTAIN_EXCEPT_SINGLE_BYTE_NUM_CHARACTER(R$string.label_photo_address_error_phone_number_contain_prohibited_character);


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f10766x = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int messageRes;

    G(int i10) {
        this.messageRes = i10;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getMessageRes() {
        return this.messageRes;
    }
}

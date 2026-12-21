package retrofit2.converter.scalars;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
final class ScalarResponseBodyConverters$CharacterResponseBodyConverter implements Converter {
    static final ScalarResponseBodyConverters$CharacterResponseBodyConverter INSTANCE = new ScalarResponseBodyConverters$CharacterResponseBodyConverter();

    ScalarResponseBodyConverters$CharacterResponseBodyConverter() {
    }

    @Override // retrofit2.Converter
    public Character convert(ResponseBody responseBody) throws IOException {
        String strString = responseBody.string();
        if (strString.length() != 1) {
            throw new IOException("Expected body of length 1 for Character conversion but was " + strString.length());
        }
        return Character.valueOf(strString.charAt(0));
    }
}

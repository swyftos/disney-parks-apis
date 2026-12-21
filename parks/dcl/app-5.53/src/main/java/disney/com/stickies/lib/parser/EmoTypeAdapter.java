package disney.com.stickies.lib.parser;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import disney.com.stickies.lib.beans.Emo;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class EmoTypeAdapter extends TypeAdapter<Emo> {
    public void write(JsonWriter jsonWriter, Emo emo) throws IOException {
    }

    /* JADX INFO: renamed from: read, reason: merged with bridge method [inline-methods] */
    public Emo m1300read(JsonReader jsonReader) throws IOException {
        Emo emo = new Emo();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "id":
                    emo.setCode(jsonReader.nextString().toLowerCase());
                    break;
                case "icon":
                    emo.setUrl(jsonReader.nextString());
                    break;
                case "sort":
                    emo.setSortNumber(Integer.valueOf(jsonReader.nextInt()));
                    break;
                case "title":
                    emo.setName(jsonReader.nextString());
                    break;
            }
        }
        jsonReader.endObject();
        return emo;
    }
}

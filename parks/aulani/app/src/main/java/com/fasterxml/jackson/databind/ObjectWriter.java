package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.FormatSchema;
import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.Versioned;
import com.fasterxml.jackson.core.io.CharacterEscapes;
import com.fasterxml.jackson.core.io.SegmentedStringWriter;
import com.fasterxml.jackson.core.io.SerializedString;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.core.util.Instantiatable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.cfg.PackageVersion;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.DefaultSerializerProvider;
import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.SerializerFactory;
import com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.Writer;
import java.text.DateFormat;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ObjectWriter implements Versioned, Serializable {
    protected static final PrettyPrinter NULL_PRETTY_PRINTER = new MinimalPrettyPrinter();
    private static final long serialVersionUID = 1;
    protected final SerializationConfig _config;
    protected final JsonFactory _generatorFactory;
    protected final GeneratorSettings _generatorSettings;
    protected final Prefetch _prefetch;
    protected final SerializerFactory _serializerFactory;
    protected final DefaultSerializerProvider _serializerProvider;

    protected ObjectWriter(ObjectMapper objectMapper, SerializationConfig serializationConfig, JavaType javaType, PrettyPrinter prettyPrinter) {
        this._config = serializationConfig;
        this._serializerProvider = objectMapper._serializerProvider;
        this._serializerFactory = objectMapper._serializerFactory;
        this._generatorFactory = objectMapper._jsonFactory;
        this._generatorSettings = prettyPrinter == null ? GeneratorSettings.empty : new GeneratorSettings(prettyPrinter, null, null, null);
        if (javaType == null || javaType.hasRawClass(Object.class)) {
            this._prefetch = Prefetch.empty;
        } else {
            this._prefetch = _prefetchRootSerializer(serializationConfig, javaType.withStaticTyping());
        }
    }

    protected ObjectWriter(ObjectMapper objectMapper, SerializationConfig serializationConfig) {
        this._config = serializationConfig;
        this._serializerProvider = objectMapper._serializerProvider;
        this._serializerFactory = objectMapper._serializerFactory;
        this._generatorFactory = objectMapper._jsonFactory;
        this._prefetch = Prefetch.empty;
        this._generatorSettings = GeneratorSettings.empty;
    }

    protected ObjectWriter(ObjectMapper objectMapper, SerializationConfig serializationConfig, FormatSchema formatSchema) {
        this._config = serializationConfig;
        this._serializerProvider = objectMapper._serializerProvider;
        this._serializerFactory = objectMapper._serializerFactory;
        this._generatorFactory = objectMapper._jsonFactory;
        this._prefetch = Prefetch.empty;
        this._generatorSettings = formatSchema == null ? GeneratorSettings.empty : new GeneratorSettings(null, formatSchema, null, null);
    }

    protected ObjectWriter(ObjectWriter objectWriter, SerializationConfig serializationConfig, GeneratorSettings generatorSettings, Prefetch prefetch) {
        this._config = serializationConfig;
        this._serializerProvider = objectWriter._serializerProvider;
        this._serializerFactory = objectWriter._serializerFactory;
        this._generatorFactory = objectWriter._generatorFactory;
        this._generatorSettings = generatorSettings;
        this._prefetch = prefetch;
    }

    protected ObjectWriter(ObjectWriter objectWriter, SerializationConfig serializationConfig) {
        this._config = serializationConfig;
        this._serializerProvider = objectWriter._serializerProvider;
        this._serializerFactory = objectWriter._serializerFactory;
        this._generatorFactory = objectWriter._generatorFactory;
        this._generatorSettings = objectWriter._generatorSettings;
        this._prefetch = objectWriter._prefetch;
    }

    protected ObjectWriter(ObjectWriter objectWriter, JsonFactory jsonFactory) {
        this._config = objectWriter._config.with(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY, jsonFactory.requiresPropertyOrdering());
        this._serializerProvider = objectWriter._serializerProvider;
        this._serializerFactory = objectWriter._serializerFactory;
        this._generatorFactory = objectWriter._generatorFactory;
        this._generatorSettings = objectWriter._generatorSettings;
        this._prefetch = objectWriter._prefetch;
    }

    @Override // com.fasterxml.jackson.core.Versioned
    public Version version() {
        return PackageVersion.VERSION;
    }

    protected ObjectWriter _new(ObjectWriter objectWriter, JsonFactory jsonFactory) {
        return new ObjectWriter(objectWriter, jsonFactory);
    }

    protected ObjectWriter _new(ObjectWriter objectWriter, SerializationConfig serializationConfig) {
        return new ObjectWriter(objectWriter, serializationConfig);
    }

    protected ObjectWriter _new(GeneratorSettings generatorSettings, Prefetch prefetch) {
        return new ObjectWriter(this, this._config, generatorSettings, prefetch);
    }

    protected SequenceWriter _newSequenceWriter(boolean z, JsonGenerator jsonGenerator, boolean z2) throws IOException {
        return new SequenceWriter(_serializerProvider(this._config), _configureGenerator(jsonGenerator), z2, this._prefetch).init(z);
    }

    public ObjectWriter with(SerializationFeature serializationFeature) {
        SerializationConfig serializationConfigWith = this._config.with(serializationFeature);
        return serializationConfigWith == this._config ? this : _new(this, serializationConfigWith);
    }

    public ObjectWriter with(SerializationFeature serializationFeature, SerializationFeature... serializationFeatureArr) {
        SerializationConfig serializationConfigWith = this._config.with(serializationFeature, serializationFeatureArr);
        return serializationConfigWith == this._config ? this : _new(this, serializationConfigWith);
    }

    public ObjectWriter withFeatures(SerializationFeature... serializationFeatureArr) {
        SerializationConfig serializationConfigWithFeatures = this._config.withFeatures(serializationFeatureArr);
        return serializationConfigWithFeatures == this._config ? this : _new(this, serializationConfigWithFeatures);
    }

    public ObjectWriter without(SerializationFeature serializationFeature) {
        SerializationConfig serializationConfigWithout = this._config.without(serializationFeature);
        return serializationConfigWithout == this._config ? this : _new(this, serializationConfigWithout);
    }

    public ObjectWriter without(SerializationFeature serializationFeature, SerializationFeature... serializationFeatureArr) {
        SerializationConfig serializationConfigWithout = this._config.without(serializationFeature, serializationFeatureArr);
        return serializationConfigWithout == this._config ? this : _new(this, serializationConfigWithout);
    }

    public ObjectWriter withoutFeatures(SerializationFeature... serializationFeatureArr) {
        SerializationConfig serializationConfigWithoutFeatures = this._config.withoutFeatures(serializationFeatureArr);
        return serializationConfigWithoutFeatures == this._config ? this : _new(this, serializationConfigWithoutFeatures);
    }

    public ObjectWriter with(JsonGenerator.Feature feature) {
        SerializationConfig serializationConfigWith = this._config.with(feature);
        return serializationConfigWith == this._config ? this : _new(this, serializationConfigWith);
    }

    public ObjectWriter withFeatures(JsonGenerator.Feature... featureArr) {
        SerializationConfig serializationConfigWithFeatures = this._config.withFeatures(featureArr);
        return serializationConfigWithFeatures == this._config ? this : _new(this, serializationConfigWithFeatures);
    }

    public ObjectWriter without(JsonGenerator.Feature feature) {
        SerializationConfig serializationConfigWithout = this._config.without(feature);
        return serializationConfigWithout == this._config ? this : _new(this, serializationConfigWithout);
    }

    public ObjectWriter withoutFeatures(JsonGenerator.Feature... featureArr) {
        SerializationConfig serializationConfigWithoutFeatures = this._config.withoutFeatures(featureArr);
        return serializationConfigWithoutFeatures == this._config ? this : _new(this, serializationConfigWithoutFeatures);
    }

    public ObjectWriter with(DateFormat dateFormat) {
        SerializationConfig serializationConfigWith = this._config.with(dateFormat);
        return serializationConfigWith == this._config ? this : _new(this, serializationConfigWith);
    }

    public ObjectWriter withDefaultPrettyPrinter() {
        return with(new DefaultPrettyPrinter());
    }

    public ObjectWriter with(FilterProvider filterProvider) {
        return filterProvider == this._config.getFilterProvider() ? this : _new(this, this._config.withFilters(filterProvider));
    }

    public ObjectWriter with(PrettyPrinter prettyPrinter) {
        GeneratorSettings generatorSettingsWith = this._generatorSettings.with(prettyPrinter);
        return generatorSettingsWith == this._generatorSettings ? this : _new(generatorSettingsWith, this._prefetch);
    }

    public ObjectWriter withRootName(String str) {
        SerializationConfig serializationConfigWithRootName = this._config.withRootName(str);
        return serializationConfigWithRootName == this._config ? this : _new(this, serializationConfigWithRootName);
    }

    public ObjectWriter with(FormatSchema formatSchema) {
        GeneratorSettings generatorSettingsWith = this._generatorSettings.with(formatSchema);
        if (generatorSettingsWith == this._generatorSettings) {
            return this;
        }
        _verifySchemaType(formatSchema);
        return _new(generatorSettingsWith, this._prefetch);
    }

    @Deprecated
    public ObjectWriter withSchema(FormatSchema formatSchema) {
        return with(formatSchema);
    }

    public ObjectWriter forType(JavaType javaType) {
        Prefetch prefetch_prefetchRootSerializer;
        if (javaType == null || javaType.hasRawClass(Object.class)) {
            prefetch_prefetchRootSerializer = Prefetch.empty;
        } else {
            prefetch_prefetchRootSerializer = _prefetchRootSerializer(this._config, javaType.withStaticTyping());
        }
        return prefetch_prefetchRootSerializer == this._prefetch ? this : _new(this._generatorSettings, prefetch_prefetchRootSerializer);
    }

    public ObjectWriter forType(Class<?> cls) {
        if (cls == Object.class) {
            return forType((JavaType) null);
        }
        return forType(this._config.constructType(cls));
    }

    public ObjectWriter forType(TypeReference<?> typeReference) {
        return forType(this._config.getTypeFactory().constructType(typeReference.getType()));
    }

    @Deprecated
    public ObjectWriter withType(JavaType javaType) {
        return forType(javaType);
    }

    @Deprecated
    public ObjectWriter withType(Class<?> cls) {
        return forType(cls);
    }

    @Deprecated
    public ObjectWriter withType(TypeReference<?> typeReference) {
        return forType(typeReference);
    }

    public ObjectWriter withView(Class<?> cls) {
        SerializationConfig serializationConfigWithView = this._config.withView(cls);
        return serializationConfigWithView == this._config ? this : _new(this, serializationConfigWithView);
    }

    public ObjectWriter with(Locale locale) {
        SerializationConfig serializationConfigWith = this._config.with(locale);
        return serializationConfigWith == this._config ? this : _new(this, serializationConfigWith);
    }

    public ObjectWriter with(TimeZone timeZone) {
        SerializationConfig serializationConfigWith = this._config.with(timeZone);
        return serializationConfigWith == this._config ? this : _new(this, serializationConfigWith);
    }

    public ObjectWriter with(Base64Variant base64Variant) {
        SerializationConfig serializationConfigWith = this._config.with(base64Variant);
        return serializationConfigWith == this._config ? this : _new(this, serializationConfigWith);
    }

    public ObjectWriter with(CharacterEscapes characterEscapes) {
        GeneratorSettings generatorSettingsWith = this._generatorSettings.with(characterEscapes);
        return generatorSettingsWith == this._generatorSettings ? this : _new(generatorSettingsWith, this._prefetch);
    }

    public ObjectWriter with(JsonFactory jsonFactory) {
        return jsonFactory == this._generatorFactory ? this : _new(this, jsonFactory);
    }

    public ObjectWriter with(ContextAttributes contextAttributes) {
        SerializationConfig serializationConfigWith = this._config.with(contextAttributes);
        return serializationConfigWith == this._config ? this : _new(this, serializationConfigWith);
    }

    public ObjectWriter withAttributes(Map<Object, Object> map) {
        SerializationConfig serializationConfigWithAttributes = this._config.withAttributes(map);
        return serializationConfigWithAttributes == this._config ? this : _new(this, serializationConfigWithAttributes);
    }

    public ObjectWriter withAttribute(Object obj, Object obj2) {
        SerializationConfig serializationConfigWithAttribute = this._config.withAttribute(obj, obj2);
        return serializationConfigWithAttribute == this._config ? this : _new(this, serializationConfigWithAttribute);
    }

    public ObjectWriter withoutAttribute(Object obj) {
        SerializationConfig serializationConfigWithoutAttribute = this._config.withoutAttribute(obj);
        return serializationConfigWithoutAttribute == this._config ? this : _new(this, serializationConfigWithoutAttribute);
    }

    public ObjectWriter withRootValueSeparator(String str) {
        GeneratorSettings generatorSettingsWithRootValueSeparator = this._generatorSettings.withRootValueSeparator(str);
        return generatorSettingsWithRootValueSeparator == this._generatorSettings ? this : _new(generatorSettingsWithRootValueSeparator, this._prefetch);
    }

    public ObjectWriter withRootValueSeparator(SerializableString serializableString) {
        GeneratorSettings generatorSettingsWithRootValueSeparator = this._generatorSettings.withRootValueSeparator(serializableString);
        return generatorSettingsWithRootValueSeparator == this._generatorSettings ? this : _new(generatorSettingsWithRootValueSeparator, this._prefetch);
    }

    public SequenceWriter writeValues(File file) throws IOException {
        return _newSequenceWriter(false, this._generatorFactory.createGenerator(file, JsonEncoding.UTF8), true);
    }

    public SequenceWriter writeValues(JsonGenerator jsonGenerator) throws IOException {
        return _newSequenceWriter(false, _configureGenerator(jsonGenerator), false);
    }

    public SequenceWriter writeValues(Writer writer) throws IOException {
        return _newSequenceWriter(false, this._generatorFactory.createGenerator(writer), true);
    }

    public SequenceWriter writeValues(OutputStream outputStream) throws IOException {
        return _newSequenceWriter(false, this._generatorFactory.createGenerator(outputStream, JsonEncoding.UTF8), true);
    }

    public SequenceWriter writeValuesAsArray(File file) throws IOException {
        return _newSequenceWriter(true, this._generatorFactory.createGenerator(file, JsonEncoding.UTF8), true);
    }

    public SequenceWriter writeValuesAsArray(JsonGenerator jsonGenerator) throws IOException {
        return _newSequenceWriter(true, jsonGenerator, false);
    }

    public SequenceWriter writeValuesAsArray(Writer writer) throws IOException {
        return _newSequenceWriter(true, this._generatorFactory.createGenerator(writer), true);
    }

    public SequenceWriter writeValuesAsArray(OutputStream outputStream) throws IOException {
        return _newSequenceWriter(true, this._generatorFactory.createGenerator(outputStream, JsonEncoding.UTF8), true);
    }

    public boolean isEnabled(SerializationFeature serializationFeature) {
        return this._config.isEnabled(serializationFeature);
    }

    public boolean isEnabled(MapperFeature mapperFeature) {
        return this._config.isEnabled(mapperFeature);
    }

    public boolean isEnabled(JsonParser.Feature feature) {
        return this._generatorFactory.isEnabled(feature);
    }

    public SerializationConfig getConfig() {
        return this._config;
    }

    @Deprecated
    public JsonFactory getJsonFactory() {
        return this._generatorFactory;
    }

    public JsonFactory getFactory() {
        return this._generatorFactory;
    }

    public TypeFactory getTypeFactory() {
        return this._config.getTypeFactory();
    }

    public boolean hasPrefetchedSerializer() {
        return this._prefetch.hasSerializer();
    }

    public ContextAttributes getAttributes() {
        return this._config.getAttributes();
    }

    public void writeValue(JsonGenerator jsonGenerator, Object obj) throws Throwable {
        _configureGenerator(jsonGenerator);
        if (this._config.isEnabled(SerializationFeature.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            _writeCloseableValue(jsonGenerator, obj, this._config);
            return;
        }
        if (this._prefetch.valueSerializer != null) {
            _serializerProvider(this._config).serializeValue(jsonGenerator, obj, this._prefetch.rootType, this._prefetch.valueSerializer);
        } else if (this._prefetch.typeSerializer != null) {
            _serializerProvider(this._config).serializePolymorphic(jsonGenerator, obj, this._prefetch.typeSerializer);
        } else {
            _serializerProvider(this._config).serializeValue(jsonGenerator, obj);
        }
        if (this._config.isEnabled(SerializationFeature.FLUSH_AFTER_WRITE_VALUE)) {
            jsonGenerator.flush();
        }
    }

    public void writeValue(File file, Object obj) throws Throwable {
        _configAndWriteValue(this._generatorFactory.createGenerator(file, JsonEncoding.UTF8), obj);
    }

    public void writeValue(OutputStream outputStream, Object obj) throws Throwable {
        _configAndWriteValue(this._generatorFactory.createGenerator(outputStream, JsonEncoding.UTF8), obj);
    }

    public void writeValue(Writer writer, Object obj) throws Throwable {
        _configAndWriteValue(this._generatorFactory.createGenerator(writer), obj);
    }

    public String writeValueAsString(Object obj) throws Throwable {
        SegmentedStringWriter segmentedStringWriter = new SegmentedStringWriter(this._generatorFactory._getBufferRecycler());
        try {
            _configAndWriteValue(this._generatorFactory.createGenerator(segmentedStringWriter), obj);
            return segmentedStringWriter.getAndClear();
        } catch (JsonProcessingException e) {
            throw e;
        } catch (IOException e2) {
            throw JsonMappingException.fromUnexpectedIOE(e2);
        }
    }

    public byte[] writeValueAsBytes(Object obj) throws Throwable {
        ByteArrayBuilder byteArrayBuilder = new ByteArrayBuilder(this._generatorFactory._getBufferRecycler());
        try {
            _configAndWriteValue(this._generatorFactory.createGenerator(byteArrayBuilder, JsonEncoding.UTF8), obj);
            byte[] byteArray = byteArrayBuilder.toByteArray();
            byteArrayBuilder.release();
            return byteArray;
        } catch (JsonProcessingException e) {
            throw e;
        } catch (IOException e2) {
            throw JsonMappingException.fromUnexpectedIOE(e2);
        }
    }

    public void acceptJsonFormatVisitor(JavaType javaType, JsonFormatVisitorWrapper jsonFormatVisitorWrapper) throws JsonMappingException {
        if (javaType == null) {
            throw new IllegalArgumentException("type must be provided");
        }
        _serializerProvider(this._config).acceptJsonFormatVisitor(javaType, jsonFormatVisitorWrapper);
    }

    public boolean canSerialize(Class<?> cls) {
        return _serializerProvider(this._config).hasSerializerFor(cls, null);
    }

    public boolean canSerialize(Class<?> cls, AtomicReference<Throwable> atomicReference) {
        return _serializerProvider(this._config).hasSerializerFor(cls, atomicReference);
    }

    protected DefaultSerializerProvider _serializerProvider(SerializationConfig serializationConfig) {
        return this._serializerProvider.createInstance(serializationConfig, this._serializerFactory);
    }

    protected void _verifySchemaType(FormatSchema formatSchema) {
        if (formatSchema != null && !this._generatorFactory.canUseSchema(formatSchema)) {
            throw new IllegalArgumentException("Can not use FormatSchema of type " + formatSchema.getClass().getName() + " for format " + this._generatorFactory.getFormatName());
        }
    }

    protected final void _configAndWriteValue(JsonGenerator jsonGenerator, Object obj) throws Throwable {
        _configureGenerator(jsonGenerator);
        if (this._config.isEnabled(SerializationFeature.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            _writeCloseable(jsonGenerator, obj, this._config);
            return;
        }
        boolean z = false;
        try {
            if (this._prefetch.valueSerializer != null) {
                _serializerProvider(this._config).serializeValue(jsonGenerator, obj, this._prefetch.rootType, this._prefetch.valueSerializer);
            } else if (this._prefetch.typeSerializer != null) {
                _serializerProvider(this._config).serializePolymorphic(jsonGenerator, obj, this._prefetch.typeSerializer);
            } else {
                _serializerProvider(this._config).serializeValue(jsonGenerator, obj);
            }
            try {
                jsonGenerator.close();
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    jsonGenerator.disable(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT);
                    try {
                        jsonGenerator.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void _writeCloseable(JsonGenerator jsonGenerator, Object obj, SerializationConfig serializationConfig) throws Throwable {
        Closeable closeable = (Closeable) obj;
        try {
            if (this._prefetch.valueSerializer != null) {
                _serializerProvider(serializationConfig).serializeValue(jsonGenerator, obj, this._prefetch.rootType, this._prefetch.valueSerializer);
            } else if (this._prefetch.typeSerializer != null) {
                _serializerProvider(serializationConfig).serializePolymorphic(jsonGenerator, obj, this._prefetch.typeSerializer);
            } else {
                _serializerProvider(serializationConfig).serializeValue(jsonGenerator, obj);
            }
            try {
                jsonGenerator.close();
                try {
                    closeable.close();
                } catch (Throwable th) {
                    closeable = null;
                    th = th;
                    jsonGenerator = null;
                    if (jsonGenerator != null) {
                        jsonGenerator.disable(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT);
                        try {
                            jsonGenerator.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (closeable != null) {
                        try {
                            closeable.close();
                            throw th;
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                jsonGenerator = null;
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private final void _writeCloseableValue(JsonGenerator jsonGenerator, Object obj, SerializationConfig serializationConfig) throws Throwable {
        Closeable closeable = (Closeable) obj;
        try {
            if (this._prefetch.valueSerializer != null) {
                _serializerProvider(serializationConfig).serializeValue(jsonGenerator, obj, this._prefetch.rootType, this._prefetch.valueSerializer);
            } else if (this._prefetch.typeSerializer != null) {
                _serializerProvider(serializationConfig).serializePolymorphic(jsonGenerator, obj, this._prefetch.typeSerializer);
            } else {
                _serializerProvider(serializationConfig).serializeValue(jsonGenerator, obj);
            }
            if (this._config.isEnabled(SerializationFeature.FLUSH_AFTER_WRITE_VALUE)) {
                jsonGenerator.flush();
            }
            try {
                closeable.close();
            } catch (Throwable th) {
                th = th;
                closeable = null;
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    protected Prefetch _prefetchRootSerializer(SerializationConfig serializationConfig, JavaType javaType) {
        if (javaType != null && this._config.isEnabled(SerializationFeature.EAGER_SERIALIZER_FETCH)) {
            try {
                JsonSerializer<Object> jsonSerializerFindTypedValueSerializer = _serializerProvider(serializationConfig).findTypedValueSerializer(javaType, true, (BeanProperty) null);
                if (jsonSerializerFindTypedValueSerializer instanceof TypeWrappedSerializer) {
                    return Prefetch.construct(javaType, ((TypeWrappedSerializer) jsonSerializerFindTypedValueSerializer).typeSerializer());
                }
                return Prefetch.construct(javaType, jsonSerializerFindTypedValueSerializer);
            } catch (JsonProcessingException unused) {
            }
        }
        return Prefetch.empty;
    }

    @Deprecated
    protected void _configureJsonGenerator(JsonGenerator jsonGenerator) {
        _configureGenerator(jsonGenerator);
    }

    protected JsonGenerator _configureGenerator(JsonGenerator jsonGenerator) {
        GeneratorSettings generatorSettings = this._generatorSettings;
        PrettyPrinter prettyPrinter = generatorSettings.prettyPrinter;
        if (prettyPrinter != null) {
            if (prettyPrinter == NULL_PRETTY_PRINTER) {
                jsonGenerator.setPrettyPrinter(null);
            } else {
                if (prettyPrinter instanceof Instantiatable) {
                    prettyPrinter = (PrettyPrinter) ((Instantiatable) prettyPrinter).createInstance();
                }
                jsonGenerator.setPrettyPrinter(prettyPrinter);
            }
        } else if (this._config.isEnabled(SerializationFeature.INDENT_OUTPUT)) {
            jsonGenerator.useDefaultPrettyPrinter();
        }
        CharacterEscapes characterEscapes = generatorSettings.characterEscapes;
        if (characterEscapes != null) {
            jsonGenerator.setCharacterEscapes(characterEscapes);
        }
        FormatSchema formatSchema = generatorSettings.schema;
        if (formatSchema != null) {
            jsonGenerator.setSchema(formatSchema);
        }
        SerializableString serializableString = generatorSettings.rootValueSeparator;
        if (serializableString != null) {
            jsonGenerator.setRootValueSeparator(serializableString);
        }
        this._config.initialize(jsonGenerator);
        return jsonGenerator;
    }

    public static final class GeneratorSettings implements Serializable {
        public static final GeneratorSettings empty = new GeneratorSettings(null, null, null, null);
        private static final long serialVersionUID = 1;
        public final CharacterEscapes characterEscapes;
        public final PrettyPrinter prettyPrinter;
        public final SerializableString rootValueSeparator;
        public final FormatSchema schema;

        public GeneratorSettings(PrettyPrinter prettyPrinter, FormatSchema formatSchema, CharacterEscapes characterEscapes, SerializableString serializableString) {
            this.prettyPrinter = prettyPrinter;
            this.schema = formatSchema;
            this.characterEscapes = characterEscapes;
            this.rootValueSeparator = serializableString;
        }

        public GeneratorSettings with(PrettyPrinter prettyPrinter) {
            if (prettyPrinter == null) {
                prettyPrinter = ObjectWriter.NULL_PRETTY_PRINTER;
            }
            return prettyPrinter == this.prettyPrinter ? this : new GeneratorSettings(prettyPrinter, this.schema, this.characterEscapes, this.rootValueSeparator);
        }

        public GeneratorSettings with(FormatSchema formatSchema) {
            return this.schema == formatSchema ? this : new GeneratorSettings(this.prettyPrinter, formatSchema, this.characterEscapes, this.rootValueSeparator);
        }

        public GeneratorSettings with(CharacterEscapes characterEscapes) {
            return this.characterEscapes == characterEscapes ? this : new GeneratorSettings(this.prettyPrinter, this.schema, characterEscapes, this.rootValueSeparator);
        }

        public GeneratorSettings withRootValueSeparator(String str) {
            if (str != null ? !str.equals(this.rootValueSeparator) : this.rootValueSeparator != null) {
                return new GeneratorSettings(this.prettyPrinter, this.schema, this.characterEscapes, str == null ? null : new SerializedString(str));
            }
            return this;
        }

        public GeneratorSettings withRootValueSeparator(SerializableString serializableString) {
            return (serializableString != null ? this.rootValueSeparator == null || !serializableString.getValue().equals(this.rootValueSeparator.getValue()) : this.rootValueSeparator != null) ? new GeneratorSettings(this.prettyPrinter, this.schema, this.characterEscapes, serializableString) : this;
        }
    }

    public static final class Prefetch implements Serializable {
        public static final Prefetch empty = new Prefetch(null, null, null);
        private static final long serialVersionUID = 1;
        public final JavaType rootType;
        public final TypeSerializer typeSerializer;
        public final JsonSerializer<Object> valueSerializer;

        private Prefetch(JavaType javaType, JsonSerializer<Object> jsonSerializer, TypeSerializer typeSerializer) {
            this.rootType = javaType;
            this.valueSerializer = jsonSerializer;
            this.typeSerializer = typeSerializer;
        }

        public static Prefetch construct(JavaType javaType, JsonSerializer<Object> jsonSerializer) {
            if (javaType == null && jsonSerializer == null) {
                return empty;
            }
            return new Prefetch(javaType, jsonSerializer, null);
        }

        public static Prefetch construct(JavaType javaType, TypeSerializer typeSerializer) {
            if (javaType == null && typeSerializer == null) {
                return empty;
            }
            return new Prefetch(javaType, null, typeSerializer);
        }

        public boolean hasSerializer() {
            return (this.valueSerializer == null && this.typeSerializer == null) ? false : true;
        }
    }
}

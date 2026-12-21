package io.cucumber.stepexpression;

import io.cucumber.cucumberexpressions.ParameterByTypeTransformer;
import io.cucumber.cucumberexpressions.ParameterType;
import io.cucumber.cucumberexpressions.ParameterTypeRegistry;
import io.cucumber.datatable.DataTableType;
import io.cucumber.datatable.DataTableTypeRegistry;
import io.cucumber.datatable.TableCellByTypeTransformer;
import io.cucumber.datatable.TableEntryByTypeTransformer;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class TypeRegistry implements cucumber.api.TypeRegistry, io.cucumber.core.api.TypeRegistry {
    private final DataTableTypeRegistry dataTableTypeRegistry;
    private final ParameterTypeRegistry parameterTypeRegistry;

    public TypeRegistry(Locale locale) {
        this.parameterTypeRegistry = new ParameterTypeRegistry(locale);
        this.dataTableTypeRegistry = new DataTableTypeRegistry(locale);
    }

    public ParameterTypeRegistry parameterTypeRegistry() {
        return this.parameterTypeRegistry;
    }

    public DataTableTypeRegistry dataTableTypeRegistry() {
        return this.dataTableTypeRegistry;
    }

    @Override // cucumber.api.TypeRegistry, io.cucumber.core.api.TypeRegistry
    public void defineParameterType(ParameterType<?> parameterType) {
        this.parameterTypeRegistry.defineParameterType(parameterType);
    }

    @Override // cucumber.api.TypeRegistry, io.cucumber.core.api.TypeRegistry
    public void defineDataTableType(DataTableType dataTableType) {
        this.dataTableTypeRegistry.defineDataTableType(dataTableType);
    }

    @Override // cucumber.api.TypeRegistry, io.cucumber.core.api.TypeRegistry
    public void setDefaultParameterTransformer(ParameterByTypeTransformer parameterByTypeTransformer) {
        this.parameterTypeRegistry.setDefaultParameterTransformer(parameterByTypeTransformer);
    }

    @Override // cucumber.api.TypeRegistry, io.cucumber.core.api.TypeRegistry
    public void setDefaultDataTableEntryTransformer(TableEntryByTypeTransformer tableEntryByTypeTransformer) {
        this.dataTableTypeRegistry.setDefaultDataTableEntryTransformer(tableEntryByTypeTransformer);
    }

    @Override // cucumber.api.TypeRegistry, io.cucumber.core.api.TypeRegistry
    public void setDefaultDataTableCellTransformer(TableCellByTypeTransformer tableCellByTypeTransformer) {
        this.dataTableTypeRegistry.setDefaultDataTableCellTransformer(tableCellByTypeTransformer);
    }
}

package io.cucumber.stepexpression;

import io.cucumber.cucumberexpressions.Group;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class ExpressionArgument implements Argument {
    private final io.cucumber.cucumberexpressions.Argument argument;

    ExpressionArgument(io.cucumber.cucumberexpressions.Argument argument) {
        this.argument = argument;
    }

    @Override // io.cucumber.stepexpression.Argument
    public Object getValue() {
        return this.argument.getValue();
    }

    public Group getGroup() {
        return this.argument.getGroup();
    }

    public String toString() {
        if (this.argument.getGroup() == null) {
            return null;
        }
        return this.argument.getGroup().getValue();
    }
}

package com.example.mcpstreaming.api.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.HashMap;
import java.util.Map;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OperationInfo
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-05T01:51:35.690154231Z[Etc/UTC]")
public class OperationInfo {

  private String description;

  @Valid
  private Map<String, String> parameters = new HashMap<>();

  private Boolean streaming;

  public OperationInfo description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Operation description
   * @return description
  */
  
  @Schema(name = "description", description = "Operation description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public OperationInfo parameters(Map<String, String> parameters) {
    this.parameters = parameters;
    return this;
  }

  public OperationInfo putParametersItem(String key, String parametersItem) {
    if (this.parameters == null) {
      this.parameters = new HashMap<>();
    }
    this.parameters.put(key, parametersItem);
    return this;
  }

  /**
   * Parameter descriptions
   * @return parameters
  */
  
  @Schema(name = "parameters", description = "Parameter descriptions", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("parameters")
  public Map<String, String> getParameters() {
    return parameters;
  }

  public void setParameters(Map<String, String> parameters) {
    this.parameters = parameters;
  }

  public OperationInfo streaming(Boolean streaming) {
    this.streaming = streaming;
    return this;
  }

  /**
   * Whether operation supports streaming
   * @return streaming
  */
  
  @Schema(name = "streaming", description = "Whether operation supports streaming", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("streaming")
  public Boolean getStreaming() {
    return streaming;
  }

  public void setStreaming(Boolean streaming) {
    this.streaming = streaming;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OperationInfo operationInfo = (OperationInfo) o;
    return Objects.equals(this.description, operationInfo.description) &&
        Objects.equals(this.parameters, operationInfo.parameters) &&
        Objects.equals(this.streaming, operationInfo.streaming);
  }

  @Override
  public int hashCode() {
    return Objects.hash(description, parameters, streaming);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OperationInfo {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    parameters: ").append(toIndentedString(parameters)).append("\n");
    sb.append("    streaming: ").append(toIndentedString(streaming)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}


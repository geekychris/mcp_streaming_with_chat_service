package com.example.mcpstreaming.api.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * McpRequest
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-05T08:11:30.371799264Z[Etc/UTC]")
public class McpRequest {

  private String id;

  private String type;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime timestamp;

  private String operation;

  @Valid
  private Map<String, Object> parameters = new HashMap<>();

  private Boolean stream = false;

  public McpRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public McpRequest(String operation) {
    this.operation = operation;
  }

  public McpRequest id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Unique message identifier
   * @return id
  */
  
  @Schema(name = "id", description = "Unique message identifier", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public McpRequest type(String type) {
    this.type = type;
    return this;
  }

  /**
   * Message type
   * @return type
  */
  
  @Schema(name = "type", description = "Message type", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public McpRequest timestamp(OffsetDateTime timestamp) {
    this.timestamp = timestamp;
    return this;
  }

  /**
   * Message timestamp
   * @return timestamp
  */
  @Valid 
  @Schema(name = "timestamp", description = "Message timestamp", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("timestamp")
  public OffsetDateTime getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(OffsetDateTime timestamp) {
    this.timestamp = timestamp;
  }

  public McpRequest operation(String operation) {
    this.operation = operation;
    return this;
  }

  /**
   * The operation to perform
   * @return operation
  */
  @NotNull 
  @Schema(name = "operation", example = "list_directory", description = "The operation to perform", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("operation")
  public String getOperation() {
    return operation;
  }

  public void setOperation(String operation) {
    this.operation = operation;
  }

  public McpRequest parameters(Map<String, Object> parameters) {
    this.parameters = parameters;
    return this;
  }

  public McpRequest putParametersItem(String key, Object parametersItem) {
    if (this.parameters == null) {
      this.parameters = new HashMap<>();
    }
    this.parameters.put(key, parametersItem);
    return this;
  }

  /**
   * Operation-specific parameters
   * @return parameters
  */
  
  @Schema(name = "parameters", description = "Operation-specific parameters", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("parameters")
  public Map<String, Object> getParameters() {
    return parameters;
  }

  public void setParameters(Map<String, Object> parameters) {
    this.parameters = parameters;
  }

  public McpRequest stream(Boolean stream) {
    this.stream = stream;
    return this;
  }

  /**
   * Whether to stream the response
   * @return stream
  */
  
  @Schema(name = "stream", description = "Whether to stream the response", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("stream")
  public Boolean getStream() {
    return stream;
  }

  public void setStream(Boolean stream) {
    this.stream = stream;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    McpRequest mcpRequest = (McpRequest) o;
    return Objects.equals(this.id, mcpRequest.id) &&
        Objects.equals(this.type, mcpRequest.type) &&
        Objects.equals(this.timestamp, mcpRequest.timestamp) &&
        Objects.equals(this.operation, mcpRequest.operation) &&
        Objects.equals(this.parameters, mcpRequest.parameters) &&
        Objects.equals(this.stream, mcpRequest.stream);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, type, timestamp, operation, parameters, stream);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class McpRequest {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    operation: ").append(toIndentedString(operation)).append("\n");
    sb.append("    parameters: ").append(toIndentedString(parameters)).append("\n");
    sb.append("    stream: ").append(toIndentedString(stream)).append("\n");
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


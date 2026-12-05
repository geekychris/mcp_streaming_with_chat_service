package com.example.mcpstreaming.api.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.OffsetDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * McpError
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-05T06:12:35.089070295Z[Etc/UTC]")
public class McpError {

  private String id;

  private String type;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime timestamp;

  private String requestId;

  private String errorCode;

  private String errorMessage;

  private String errorType;

  public McpError id(String id) {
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

  public McpError type(String type) {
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

  public McpError timestamp(OffsetDateTime timestamp) {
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

  public McpError requestId(String requestId) {
    this.requestId = requestId;
    return this;
  }

  /**
   * ID of the originating request
   * @return requestId
  */
  
  @Schema(name = "request_id", description = "ID of the originating request", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("request_id")
  public String getRequestId() {
    return requestId;
  }

  public void setRequestId(String requestId) {
    this.requestId = requestId;
  }

  public McpError errorCode(String errorCode) {
    this.errorCode = errorCode;
    return this;
  }

  /**
   * Error code
   * @return errorCode
  */
  
  @Schema(name = "error_code", description = "Error code", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("error_code")
  public String getErrorCode() {
    return errorCode;
  }

  public void setErrorCode(String errorCode) {
    this.errorCode = errorCode;
  }

  public McpError errorMessage(String errorMessage) {
    this.errorMessage = errorMessage;
    return this;
  }

  /**
   * Human-readable error message
   * @return errorMessage
  */
  
  @Schema(name = "error_message", description = "Human-readable error message", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("error_message")
  public String getErrorMessage() {
    return errorMessage;
  }

  public void setErrorMessage(String errorMessage) {
    this.errorMessage = errorMessage;
  }

  public McpError errorType(String errorType) {
    this.errorType = errorType;
    return this;
  }

  /**
   * Type of error that occurred
   * @return errorType
  */
  
  @Schema(name = "error_type", description = "Type of error that occurred", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("error_type")
  public String getErrorType() {
    return errorType;
  }

  public void setErrorType(String errorType) {
    this.errorType = errorType;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    McpError mcpError = (McpError) o;
    return Objects.equals(this.id, mcpError.id) &&
        Objects.equals(this.type, mcpError.type) &&
        Objects.equals(this.timestamp, mcpError.timestamp) &&
        Objects.equals(this.requestId, mcpError.requestId) &&
        Objects.equals(this.errorCode, mcpError.errorCode) &&
        Objects.equals(this.errorMessage, mcpError.errorMessage) &&
        Objects.equals(this.errorType, mcpError.errorType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, type, timestamp, requestId, errorCode, errorMessage, errorType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class McpError {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    requestId: ").append(toIndentedString(requestId)).append("\n");
    sb.append("    errorCode: ").append(toIndentedString(errorCode)).append("\n");
    sb.append("    errorMessage: ").append(toIndentedString(errorMessage)).append("\n");
    sb.append("    errorType: ").append(toIndentedString(errorType)).append("\n");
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


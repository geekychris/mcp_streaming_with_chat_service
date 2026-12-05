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
 * McpStreamChunk
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-05T06:12:35.089070295Z[Etc/UTC]")
public class McpStreamChunk {

  private String id;

  private String type;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime timestamp;

  private String requestId;

  private Long sequenceNumber;

  private Object data;

  private Boolean isFinal = false;

  public McpStreamChunk id(String id) {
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

  public McpStreamChunk type(String type) {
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

  public McpStreamChunk timestamp(OffsetDateTime timestamp) {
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

  public McpStreamChunk requestId(String requestId) {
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

  public McpStreamChunk sequenceNumber(Long sequenceNumber) {
    this.sequenceNumber = sequenceNumber;
    return this;
  }

  /**
   * Sequence number of this chunk
   * @return sequenceNumber
  */
  
  @Schema(name = "sequence_number", description = "Sequence number of this chunk", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sequence_number")
  public Long getSequenceNumber() {
    return sequenceNumber;
  }

  public void setSequenceNumber(Long sequenceNumber) {
    this.sequenceNumber = sequenceNumber;
  }

  public McpStreamChunk data(Object data) {
    this.data = data;
    return this;
  }

  /**
   * Chunk data
   * @return data
  */
  
  @Schema(name = "data", description = "Chunk data", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("data")
  public Object getData() {
    return data;
  }

  public void setData(Object data) {
    this.data = data;
  }

  public McpStreamChunk isFinal(Boolean isFinal) {
    this.isFinal = isFinal;
    return this;
  }

  /**
   * Whether this is the final chunk
   * @return isFinal
  */
  
  @Schema(name = "is_final", description = "Whether this is the final chunk", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("is_final")
  public Boolean getIsFinal() {
    return isFinal;
  }

  public void setIsFinal(Boolean isFinal) {
    this.isFinal = isFinal;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    McpStreamChunk mcpStreamChunk = (McpStreamChunk) o;
    return Objects.equals(this.id, mcpStreamChunk.id) &&
        Objects.equals(this.type, mcpStreamChunk.type) &&
        Objects.equals(this.timestamp, mcpStreamChunk.timestamp) &&
        Objects.equals(this.requestId, mcpStreamChunk.requestId) &&
        Objects.equals(this.sequenceNumber, mcpStreamChunk.sequenceNumber) &&
        Objects.equals(this.data, mcpStreamChunk.data) &&
        Objects.equals(this.isFinal, mcpStreamChunk.isFinal);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, type, timestamp, requestId, sequenceNumber, data, isFinal);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class McpStreamChunk {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    requestId: ").append(toIndentedString(requestId)).append("\n");
    sb.append("    sequenceNumber: ").append(toIndentedString(sequenceNumber)).append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    isFinal: ").append(toIndentedString(isFinal)).append("\n");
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

